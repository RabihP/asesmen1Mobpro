package com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.ui.screen

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.R

@Composable
fun DeleteAlertDialog(
onDismissRequest: () -> Unit,
onConfirmation: () -> Unit
){
    AlertDialog(
        text = { Text(text = stringResource(R.string.delete_confirm)) },
        confirmButton = {
            TextButton(onClick = { onConfirmation() }) {
                Text(text = stringResource(R.string.delete))
            }
        },
        dismissButton = {
            TextButton(onClick = { onDismissRequest() }) {
                Text(text = stringResource(R.string.cancel))
            }
        },
        onDismissRequest = { onDismissRequest() }
    )
}