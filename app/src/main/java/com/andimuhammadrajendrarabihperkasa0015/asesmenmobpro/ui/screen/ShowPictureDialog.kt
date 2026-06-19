package com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.ui.screen

import android.content.res.Configuration
import android.graphics.Bitmap
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.R
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.model.Abnormality
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.network.AbnoApi
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.ui.theme.AsesmenMobproTheme

@Composable
fun ShowPictureDialog(
    bitmap: Bitmap?,
    abnormality: Abnormality? = null,
    onDismissRequest: () -> Unit,
    onConfirmation: (String, String, String) -> Unit
) {
    val radioOptions = listOf(
        stringResource(R.string.zayin),
        stringResource(R.string.teth),
        stringResource(R.string.he),
        stringResource(R.string.waw),
        stringResource(R.string.aleph)
    )
    var name by remember { mutableStateOf(abnormality?.name ?: "") }
    var codeName by remember { mutableStateOf(abnormality?.codeName ?: "") }
    var riskLevel by remember { mutableStateOf(abnormality?.riskLevel ?: radioOptions[0]) }

    Dialog(onDismissRequest = {onDismissRequest()}){
        Card(
            modifier = Modifier.padding(16.dp),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                if (bitmap != null) {
                    Image(
                        bitmap = bitmap.asImageBitmap(),
                        contentDescription = null,
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(1f)
                    )
                } else if (abnormality != null) {
                    AsyncImage(
                        model = ImageRequest.Builder(LocalContext.current)
                            .data(AbnoApi.getAbnoUrl(abnormality.imageUrl))
                            .crossfade(true)
                            .build(),
                        contentDescription = stringResource(R.string.picture, abnormality.name),
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(1f)
                    )
                }

                OutlinedTextField(
                    value = name,
                    onValueChange = {name = it},
                    label = { Text(text = stringResource(R.string.name)) },
                    maxLines = 1,
                    keyboardOptions = KeyboardOptions(
                        capitalization = KeyboardCapitalization.Words,
                        imeAction = ImeAction.Next
                    ),
                    modifier = Modifier.padding(top = 8.dp)
                )
                OutlinedTextField(
                    value = codeName,
                    onValueChange = {codeName = it},
                    label = { Text(text = stringResource(R.string.code_name)) },
                    maxLines = 1,
                    keyboardOptions = KeyboardOptions(
                        capitalization = KeyboardCapitalization.Sentences,
                        imeAction = ImeAction.Next
                    ),
                    modifier = Modifier.padding(top = 8.dp)
                )
                Text(
                    text = stringResource(R.string.risk_level),
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(start = 10.dp, top = 8.dp)
                )
                Row(
                    modifier = Modifier.padding(top = 2.dp)
                ) {
                    radioOptions.forEach { text ->
                        RiskLevelOption(
                            risk = text,
                            isSelected = riskLevel == text,
                            modifier = Modifier.selectable(
                                selected = riskLevel == text,
                                onClick = {riskLevel = text},
                                role = Role.RadioButton
                            ).padding(start = 16.dp)
                        )
                    }
                }
                Row(
                    modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
                    horizontalArrangement = Arrangement.Center
                ){
                    OutlinedButton(
                        onClick = {onDismissRequest() },
                        modifier = Modifier.padding(8.dp)
                    ) {
                        Text(text = stringResource(R.string.cancel))
                    }
                    OutlinedButton(
                        onClick = {onConfirmation(name, codeName, riskLevel) },
                        enabled = name.isNotEmpty() && codeName.isNotEmpty() && riskLevel.isNotEmpty(),
                        modifier = Modifier.padding(8.dp)
                    ) {
                        Text(text = stringResource(R.string.save))
                    }
                }
            }
        }
    }
}

@Composable
fun RiskLevelOption(risk: String, isSelected: Boolean, modifier: Modifier){
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        RadioButton(selected = isSelected, onClick = null)
        Text(
            text = risk,
            style = MaterialTheme.typography.bodySmall,
            modifier = Modifier.padding(start = 1.dp)
        )
    }
}

@Preview(showBackground = true)
@Preview(uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
@Composable
fun AddDialogPreview() {
    AsesmenMobproTheme {
        ShowPictureDialog(
            bitmap = null,
            onDismissRequest = {},
            onConfirmation = { _, _ ,_-> }
        )
    }
}