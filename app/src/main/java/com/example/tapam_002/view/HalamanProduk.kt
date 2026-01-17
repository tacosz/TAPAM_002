package com.example.tapam_002.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.tapam_002.modeldata.Produk
import com.example.tapam_002.viewmodel.ProdukViewModel
import com.example.tapam_002.viewmodel.ProdukUiState
import androidx.compose.foundation.text.KeyboardOptions
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HalamanProduk(
    onNavigateBack: () -> Unit,
    viewModel: ProdukViewModel = viewModel(factory = ProdukViewModel.Factory)
) {
    var showAddDialog by remember { mutableStateOf(false) }
    var showEditDialog by remember { mutableStateOf(false) }
    var selectedProduk by remember { mutableStateOf<Produk?>(null) }
    var showDeleteDialog by remember { mutableStateOf<Produk?>(null) }
    val snackbarHostState = remember { SnackbarHostState() }

    Scaffold(
        snackbarHost = {
            SnackbarHost(
                hostState = snackbarHostState,
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight(Alignment.Top)
            )
        },
        topBar = {
            TopAppBar(
                title = { Text("Kelola Produk") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Kembali")
                    }
                },
                actions = {
                    IconButton(onClick = { viewModel.getAllProduk() }) {
                        Icon(Icons.Default.Refresh, contentDescription = "Refresh")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showAddDialog = true }) {
                Icon(Icons.Default.Add, contentDescription = "Tambah Produk")
            }
        }
    ) { paddingValues ->
        when (val state = viewModel.uiState) {
            is ProdukUiState.Loading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
            is ProdukUiState.Success -> {
                if (state.produkList.isEmpty()) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(paddingValues),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("Belum ada data produk")
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(paddingValues),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(state.produkList) { produk ->
                            ProdukCard(
                                produk = produk,
                                onEdit = {
                                    selectedProduk = produk
                                    showEditDialog = true
                                },
                                onDelete = { showDeleteDialog = produk }
                            )
                        }
                    }
                }
            }
            is ProdukUiState.Error -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("Error: ${state.message}", color = MaterialTheme.colorScheme.error)
                        Spacer(modifier = Modifier.height(8.dp))
                        Button(onClick = { viewModel.getAllProduk() }) {
                            Text("Coba Lagi")
                        }
                    }
                }
            }
        }
    }

    if (showAddDialog) {
        ProdukDialog(
            title = "Tambah Produk",
            onDismiss = { showAddDialog = false },
            onConfirm = { nama, jumlah ->
                viewModel.createProduk(nama, jumlah) {
                    showAddDialog = false
                }
            }
        )
    }

    if (showEditDialog && selectedProduk != null) {
        ProdukDialog(
            title = "Edit Produk",
            produk = selectedProduk,
            onDismiss = {showEditDialog = false },
            onConfirm = { nama, jumlah ->
                viewModel.updateProduk(
                    id = selectedProduk!!.idProduk,
                    nama = nama,
                    jumlah = jumlah,
                    onSuccess = {
                        showEditDialog = false
                        selectedProduk = null
                    },
                    onError = { error ->
                        kotlinx.coroutines.MainScope().launch {
                            snackbarHostState.showSnackbar(error)
                        }
                    }
                )
            }
        )
    }

    showDeleteDialog?.let { produk ->
        AlertDialog(
            onDismissRequest = { showDeleteDialog = null },
            title = { Text("Hapus Produk") },
            text = { Text("Yakin ingin menghapus ${produk.namaProduk}?") },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel.deleteProduk(
                            id = produk.idProduk,
                            onError = { error ->
                                kotlinx.coroutines.MainScope().launch {
                                    snackbarHostState.showSnackbar(error)
                                }
                            }
                        )
                        showDeleteDialog = null
                    }
                ) {
                    Text("Hapus")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = null }) {
                    Text("Batal")
                }
            }
        )
    }
}

@Composable
fun ProdukCard(
    produk: Produk,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = produk.namaProduk,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = "Stok: ${produk.jumlahProduk}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Row {
                IconButton(onClick = onEdit) {
                    Icon(Icons.Default.Edit, contentDescription = "Edit")
                }
                IconButton(onClick = onDelete) {
                    Icon(Icons.Default.Delete, contentDescription = "Hapus", tint = MaterialTheme.colorScheme.error)
                }
            }
        }
    }
}

@Composable
fun ProdukDialog(
    title: String,
    produk: Produk? = null,
    onDismiss: () -> Unit,
    onConfirm: (String, Int) -> Unit
) {
    var nama by remember { mutableStateOf(produk?.namaProduk ?: "") }
    var jumlah by remember { mutableStateOf(produk?.jumlahProduk?.toString() ?: "") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = nama,
                    onValueChange = { nama = it },
                    label = { Text("Nama Produk") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                OutlinedTextField(
                    value = jumlah,
                    onValueChange = { jumlah = it.filter { char -> char.isDigit() } },
                    label = { Text("Jumlah Stok") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    val qty = jumlah.toIntOrNull() ?: 0
                    if (nama.isNotBlank() && qty > 0) {
                        onConfirm(nama, qty)
                    }
                },
                enabled = nama.isNotBlank() && (jumlah.toIntOrNull() ?: 0) > 0
            ) {
                Text("Simpan")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Batal")
            }
        }
    )
}
