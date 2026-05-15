package com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.ui.dialogues

import android.content.res.Configuration
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.R
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.ui.theme.AsesmenMobproTheme


@Composable
fun DisplayAlertDialog(
    onDismissRequest: () -> Unit,
    onConfirmation: () -> Unit
){
    AlertDialog(
        text = { Text(text = stringResource(R.string.delete_message)) },
        confirmButton = {
            TextButton(onClick = { onConfirmation()}) {
                Text(text = stringResource(R.string.delete))
            }
        },
        dismissButton = {
            TextButton(onClick = {onDismissRequest()}) {
                Text(text = stringResource(R.string.cancel))
            }
        },
        onDismissRequest = {onDismissRequest()}
    )
}

@Preview(showBackground = true)
@Preview(uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
@Composable
fun DialogPreview(){
    AsesmenMobproTheme {
        DisplayAlertDialog(
            {},
            {}
        )
    }
}