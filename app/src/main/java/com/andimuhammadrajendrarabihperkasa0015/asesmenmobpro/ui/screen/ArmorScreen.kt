package com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.ui.screen

import android.content.res.Configuration
import android.widget.Toast
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.R
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.model.ArmorViewModel
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.model.Logo
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.ui.dialogues.DisplayAlertDialog
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.ui.theme.AsesmenMobproTheme
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.util.ViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArmorScreen(navController: NavHostController, id: Long? = null){
    val context = LocalContext.current
    val factory = ViewModelFactory(context)
    val viewModel: ArmorViewModel = viewModel(factory = factory)
    var showDialog by remember { mutableStateOf(false) }

    val gradeOptions = listOf(
        stringResource(R.string.zayin),
        stringResource(R.string.teth),
        stringResource(R.string.he),
        stringResource(R.string.waw),
        stringResource(R.string.aleph)
    )
    var name by remember { mutableStateOf("")}
    var grade by remember { mutableStateOf(gradeOptions[0])}
    var redRes by remember { mutableStateOf("") }
    var whiteRes by remember { mutableStateOf("") }
    var blackRes by remember { mutableStateOf("") }
    var paleRes by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        if (id == null) return@LaunchedEffect
        val data = viewModel.getArmor(id) ?: return@LaunchedEffect
        name = data.name
        grade = data.grade
        redRes = data.redRes.toString()
        whiteRes = data.whiteRes.toString()
        blackRes = data.blackRes.toString()
        paleRes = data.paleRes.toString()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.go_back),
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                } ,
                title = {
                    if (id==null)
                        Text(text = stringResource(id = R.string.add_armor))
                    else
                        Text(text = stringResource(id = R.string.edit_armor))
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.errorContainer,
                    titleContentColor = MaterialTheme.colorScheme.onBackground
                ),
                actions = {
                    IconButton({
                        if (name == ""){
                            Toast.makeText(context,R.string.invalid, Toast.LENGTH_LONG).show()
                            return@IconButton
                        }
                        if (id == null){
                            viewModel.insert(
                                name,
                                grade,
                                redRes.toDouble(),
                                whiteRes.toDouble(),
                                blackRes.toDouble(),
                                paleRes.toDouble()
                            )
                        } else {
                            viewModel.update(
                                id,
                                name,
                                grade,
                                redRes.toDouble(),
                                whiteRes.toDouble(),
                                blackRes.toDouble(),
                                paleRes.toDouble()
                            )
                        }
                        navController.popBackStack()
                    }) {
                        Icon(
                            imageVector = Icons.Outlined.Check,
                            contentDescription = stringResource(R.string.save),
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                    if (id != null){
                        DeleteAction {
                            showDialog = true
                        }
                    }
                }
            )
        }
    ){
        padding ->
        FormArmor(
            name = name,
            onNameChange = {name = it},
            gradeOptions = gradeOptions,
            grade = grade,
            onGradeChange = {grade = it},
            redRes = redRes,
            onRedResChange = {redRes = it},
            whiteRes = whiteRes,
            onWhiteResChange = {whiteRes = it},
            blackRes = blackRes,
            onBlackResChange = {blackRes = it},
            paleRes = paleRes,
            onPaleResChange = {paleRes = it},

            modifier = Modifier.padding(padding)
        )
        if (id != null && showDialog){
            DisplayAlertDialog(
                onDismissRequest = {showDialog = false}
            ) {
                showDialog = false
                viewModel.delete(id)
                navController.popBackStack()
            }
        }
    }
}

@Composable
fun FormArmor(
    name: String, onNameChange: (String) -> Unit,
    gradeOptions: List<String>,
    grade: String, onGradeChange: (String) -> Unit,
    redRes: String, onRedResChange: (String) -> Unit,
    whiteRes: String, onWhiteResChange: (String) -> Unit,
    blackRes: String, onBlackResChange: (String) -> Unit,
    paleRes: String, onPaleResChange: (String) -> Unit,

    modifier : Modifier
){
    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        OutlinedTextField(
            value = name,
            onValueChange = {onNameChange(it)},
            label = {Text(text= stringResource(R.string.name))},
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                capitalization = KeyboardCapitalization.Words,
                imeAction = ImeAction.Next
            ),
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = redRes,
            onValueChange = {onRedResChange(it)},
            label = {Text(text= stringResource(R.string.redRes))},
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number,
                imeAction = ImeAction.Next
            ),
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = whiteRes,
            onValueChange = {onWhiteResChange(it)},
            label = {Text(text= stringResource(R.string.whiteRes))},
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number,
                imeAction = ImeAction.Next
            ),
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = blackRes,
            onValueChange = {onBlackResChange(it)},
            label = {Text(text= stringResource(R.string.blackRes))},
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number,
                imeAction = ImeAction.Next
            ),
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = paleRes,
            onValueChange = {onPaleResChange(it)},
            label = {Text(text= stringResource(R.string.paleRes))},
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number,
                imeAction = ImeAction.Next
            ),
            modifier = Modifier.fillMaxWidth()
        )
        Column(
            modifier = Modifier.padding(top = 6.dp).border(1.dp, Color.Gray, RoundedCornerShape(4.dp))
        ) {
            Text(
                text = stringResource(R.string.ego_grade) ,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(start = 40.dp)
            )
            gradeOptions.forEach { text ->
                GradeOption(
                    grade = text,
                    isSelected = grade== text,
                    modifier = Modifier.selectable(
                        selected = grade == text,
                        onClick = {onGradeChange(text)},
                        role = Role.RadioButton
                    ).weight(1f).padding(16.dp)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Preview(uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
@Composable
fun ArmorScreenPreview() {
    AsesmenMobproTheme {
        ArmorScreen(rememberNavController())
    }
}
