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
import com.example.tapam_002.modeldata.Pengirim
import com.example.tapam_002.viewmodel.PengirimViewModel
import com.example.tapam_002.viewmodel.PengirimUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HalamanPengirim(
    onNavigateBack: () -> Unit,
    viewModel: PengirimViewModel = viewModel(factory = PengirimViewModel.Factory)
) {
    var showAddDialog by remember { mutableStateOf(false) }
    var showEditDialog by remember { mutableStateOf(false) }
    var selectedPengirim by remember { mutableStateOf<Pengirim?>(null) }
    var showDeleteDialog by remember { mutableStateOf<Pengirim?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Kelola Pengirim") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Kembali")
                    }
                },
                actions = {
                    IconButton(onClick = { viewModel.getAllPengirim() }) {
                        Icon(Icons.Default.Refresh, contentDescription = "Refresh")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showAddDialog = true }) {
                Icon(Icons.Default.Add, contentDescription = "Tambah Pengirim")
            }
        }
    ) { paddingValues ->
        when (val state = viewModel.uiState) {
            is PengirimUiState.Loading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
            is PengirimUiState.Success -> {
                if (state.pengirimList.isEmpty()) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(paddingValues),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("Belum ada data pengirim")
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(paddingValues),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(state.pengirimList) { pengirim ->
                            PengirimCard(
                                pengirim = pengirim,
                                onEdit = {
                                    selectedPengirim = pengirim
                                    showEditDialog = true
                                },
                                onDelete = { showDeleteDialog = pengirim }
                            )
                        }
                    }
                }
            }
            is PengirimUiState.Error -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("Error: ${state.message}", color = MaterialTheme.colorScheme.error)
                        Spacer(modifier = Modifier.height(8.dp))
                        Button(onClick = { viewModel.getAllPengirim() }) {
                            Text("Coba Lagi")
                        }
                    }
                }
            }
        }
    }

    if (showAddDialog) {
        PengirimDialog(
            title = "Tambah Pengirim",
            onDismiss = { showAddDialog = false },
            onConfirm = { nama, noTelp ->
                viewModel.createPengirim(nama, noTelp) {
                    showAddDialog = false
                }
            }
        )
    }

    if (showEditDialog && selectedPengirim != null) {
        PengirimDialog(
            title = "Edit Pengirim",
            pengirim = selectedPengirim,
            onDismiss = { showEditDialog = false },
            onConfirm = { nama, noTelp ->
                viewModel.updatePengirim(selectedPengirim!!.idPengirim, nama, noTelp) {
                    showEditDialog = false
                    selectedPengirim = null
                }
            }
        )
    }

    showDeleteDialog?.let { pengirim ->
        AlertDialog(
            onDismissRequest = { showDeleteDialog = null },
            title = { Text("Hapus Pengirim") },
            text = { Text("Yakin ingin menghapus ${pengirim.namaPengirim}?") },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel.deletePengirim(pengirim.idPengirim)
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
fun PengirimCard(
    pengirim: Pengirim,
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
                    text = pengirim.namaPengirim,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = "No. Telp: ${pengirim.noTelp}",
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
fun PengirimDialog(
    title: String,
    pengirim: Pengirim? = null,
    onDismiss: () -> Unit,
    onConfirm: (String, String) -> Unit
) {
    var nama by remember { mutableStateOf(pengirim?.namaPengirim ?: "") }
    var noTelp by remember { mutableStateOf(pengirim?.noTelp ?: "") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = nama,
                    onValueChange = { nama = it },
                    label = { Text("Nama Pengirim") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                OutlinedTextField(
                    value = noTelp,
                    onValueChange = { noTelp = it.filter { char -> char.isDigit() } },
                    label = { Text("No. Telepon") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone)
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    if (nama.isNotBlank() && noTelp.isNotBlank()) {
                        onConfirm(nama, noTelp)
                    }
                },
                enabled = nama.isNotBlank() && noTelp.isNotBlank()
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
