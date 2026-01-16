package com.example.tapam_002.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.tapam_002.modeldata.Pengiriman
import com.example.tapam_002.viewmodel.PengirimanViewModel
import com.example.tapam_002.viewmodel.PengirimanUiState
import com.example.tapam_002.viewmodel.ProdukViewModel
import com.example.tapam_002.viewmodel.PengirimViewModel
import com.example.tapam_002.viewmodel.ProdukUiState
import com.example.tapam_002.viewmodel.PengirimUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HalamanPengiriman(
    onNavigateBack: () -> Unit,
    viewModel: PengirimanViewModel = viewModel(factory = PengirimanViewModel.Factory),
    produkViewModel: ProdukViewModel = viewModel(factory = ProdukViewModel.Factory),
    pengirimViewModel: PengirimViewModel = viewModel(factory = PengirimViewModel.Factory)
) {
    var showAddDialog by remember { mutableStateOf(false) }
    var showEditDialog by remember { mutableStateOf(false) }
    var selectedPengiriman by remember { mutableStateOf<Pengiriman?>(null) }
    var showDeleteDialog by remember { mutableStateOf<Pengiriman?>(null) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Kelola Pengiriman") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Kembali")
                    }
                },
                actions = {
                    IconButton(onClick = { viewModel.getAllPengiriman() }) {
                        Icon(Icons.Default.Refresh, contentDescription = "Refresh")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showAddDialog = true }) {
                Icon(Icons.Default.Add, contentDescription = "Tambah Pengiriman")
            }
        },
        snackbarHost = {
            errorMessage?.let { message ->
                Snackbar(
                    action = {
                        TextButton(onClick = { errorMessage = null }) {
                            Text("OK")
                        }
                    }
                ) {
                    Text(message)
                }
            }
        }
    ) { paddingValues ->
        when (val state = viewModel.uiState) {
            is PengirimanUiState.Loading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
            is PengirimanUiState.Success -> {
                if (state.pengirimanList.isEmpty()) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(paddingValues),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("Belum ada data pengiriman")
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(paddingValues),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(state.pengirimanList) { pengiriman ->
                            PengirimanCard(
                                pengiriman = pengiriman,
                                onEdit = {
                                    selectedPengiriman = pengiriman
                                    showEditDialog = true
                                },
                                onDelete = { showDeleteDialog = pengiriman }
                            )
                        }
                    }
                }
            }
            is PengirimanUiState.Error -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("Error: ${state.message}", color = MaterialTheme.colorScheme.error)
                        Spacer(modifier = Modifier.height(8.dp))
                        Button(onClick = { viewModel.getAllPengiriman() }) {
                            Text("Coba Lagi")
                        }
                    }
                }
            }
        }
    }

    if (showAddDialog) {
        PengirimanDialog(
            title = "Tambah Pengiriman",
            produkViewModel = produkViewModel,
            pengirimViewModel = pengirimViewModel,
            onDismiss = { showAddDialog = false },
            onConfirm = { idProduk, idPengirim, jumlah ->
                viewModel.createPengiriman(
                    idProduk = idProduk,
                    idPengirim = idPengirim,
                    jumlahDikirim = jumlah,
                    onSuccess = { showAddDialog = false },
                    onError = { errorMessage = it }
                )
            }
        )
    }

    if (showEditDialog && selectedPengiriman != null) {
        PengirimanDialog(
            title = "Edit Pengiriman",
            pengiriman = selectedPengiriman,
            produkViewModel = produkViewModel,
            pengirimViewModel = pengirimViewModel,
            onDismiss = { showEditDialog = false },
            onConfirm = { idProduk, idPengirim, jumlah ->
                viewModel.updatePengiriman(
                    id = selectedPengiriman!!.idPengiriman,
                    idProduk = idProduk,
                    idPengirim = idPengirim,
                    jumlahDikirim = jumlah,
                    onSuccess = {
                        showEditDialog = false
                        selectedPengiriman = null
                    },
                    onError = { errorMessage = it }
                )
            }
        )
    }

    showDeleteDialog?.let { pengiriman ->
        AlertDialog(
            onDismissRequest = { showDeleteDialog = null },
            title = { Text("Hapus Pengiriman") },
            text = { Text("Yakin ingin menghapus pengiriman ${pengiriman.namaProduk} ke ${pengiriman.namaPengirim}?") },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel.deletePengiriman(
                            id = pengiriman.idPengiriman,
                            onError = { errorMessage = it }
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
fun PengirimanCard(
    pengiriman: Pengiriman,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Produk: ${pengiriman.namaProduk}",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = "Pengirim: ${pengiriman.namaPengirim}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "Jumlah: ${pengiriman.jumlahDikirim}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "Tanggal: ${pengiriman.tanggalPengiriman}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.outline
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
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PengirimanDialog(
    title: String,
    pengiriman: Pengiriman? = null,
    produkViewModel: ProdukViewModel,
    pengirimViewModel: PengirimViewModel,
    onDismiss: () -> Unit,
    onConfirm: (Int, Int, Int) -> Unit
) {
    var selectedProdukId by remember { mutableStateOf(pengiriman?.idProduk ?: 0) }
    var selectedPengirimId by remember { mutableStateOf(pengiriman?.idPengirim ?: 0) }
    var jumlah by remember { mutableStateOf(pengiriman?.jumlahDikirim?.toString() ?: "") }
    var expandedProduk by remember { mutableStateOf(false) }
    var expandedPengirim by remember { mutableStateOf(false) }

    val produkState = produkViewModel.uiState
    val pengirimState = pengirimViewModel.uiState

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                // Dropdown Produk
                ExposedDropdownMenuBox(
                    expanded = expandedProduk,
                    onExpandedChange = { expandedProduk = !expandedProduk }
                ) {
                    OutlinedTextField(
                        value = when (val state = produkState) {
                            is ProdukUiState.Success -> {
                                state.produkList.find { it.idProduk == selectedProdukId }?.namaProduk ?: "Pilih Produk"
                            }
                            else -> "Pilih Produk"
                        },
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Produk") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedProduk) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor()
                    )
                    ExposedDropdownMenu(
                        expanded = expandedProduk,
                        onDismissRequest = { expandedProduk = false }
                    ) {
                        when (val state = produkState) {
                            is ProdukUiState.Success -> {
                                state.produkList.forEach { produk ->
                                    DropdownMenuItem(
                                        text = { Text("${produk.namaProduk} (Stok: ${produk.jumlahProduk})") },
                                        onClick = {
                                            selectedProdukId = produk.idProduk
                                            expandedProduk = false
                                        }
                                    )
                                }
                            }
                            else -> {
                                DropdownMenuItem(
                                    text = { Text("Loading...") },
                                    onClick = {}
                                )
                            }
                        }
                    }
                }

                // Dropdown Pengirim
                ExposedDropdownMenuBox(
                    expanded = expandedPengirim,
                    onExpandedChange = { expandedPengirim = !expandedPengirim }
                ) {
                    OutlinedTextField(
                        value = when (val state = pengirimState) {
                            is PengirimUiState.Success -> {
                                state.pengirimList.find { it.idPengirim == selectedPengirimId }?.namaPengirim ?: "Pilih Pengirim"
                            }
                            else -> "Pilih Pengirim"
                        },
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Pengirim") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedPengirim) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor()
                    )
                    ExposedDropdownMenu(
                        expanded = expandedPengirim,
                        onDismissRequest = { expandedPengirim = false }
                    ) {
                        when (val state = pengirimState) {
                            is PengirimUiState.Success -> {
                                state.pengirimList.forEach { pengirim ->
                                    DropdownMenuItem(
                                        text = { Text("${pengirim.namaPengirim} (${pengirim.noTelp})") },
                                        onClick = {
                                            selectedPengirimId = pengirim.idPengirim
                                            expandedPengirim = false
                                        }
                                    )
                                }
                            }
                            else -> {
                                DropdownMenuItem(
                                    text = { Text("Loading...") },
                                    onClick = {}
                                )
                            }
                        }
                    }
                }

                OutlinedTextField(
                    value = jumlah,
                    onValueChange = { jumlah = it.filter { char -> char.isDigit() } },
                    label = { Text("Jumlah Dikirim") },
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
                    if (selectedProdukId > 0 && selectedPengirimId > 0 && qty > 0) {
                        onConfirm(selectedProdukId, selectedPengirimId, qty)
                    }
                },
                enabled = selectedProdukId > 0 && selectedPengirimId > 0 && jumlah.toIntOrNull() != null && jumlah.toInt() > 0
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
