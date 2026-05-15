package com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.ui.screen

import android.content.res.Configuration
import android.widget.Toast
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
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
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.model.Logo
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.model.WeaponViewModel
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.ui.dialogues.DisplayAlertDialog
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.ui.theme.AsesmenMobproTheme
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.util.ViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeaponScreen(navController: NavHostController, id: Long? = null){
    val context = LocalContext.current
    val factory = ViewModelFactory(context)
    val viewModel: WeaponViewModel = viewModel(factory = factory)
    var showDialog by remember { mutableStateOf(false) }
    val gradeOptions = listOf(
        stringResource(R.string.zayin),
        stringResource(R.string.teth),
        stringResource(R.string.he),
        stringResource(R.string.waw),
        stringResource(R.string.aleph)
    )
    val damageOptions = listOf(
        stringResource(R.string.red),
        stringResource(R.string.white),
        stringResource(R.string.black),
        stringResource(R.string.pale)
    )
    var name by remember { mutableStateOf("")}
    var grade by remember { mutableStateOf(gradeOptions[0])}
    var damageType by remember { mutableStateOf(damageOptions[0])}
    var damage by remember { mutableStateOf("") }
    var attackSpeed by remember { mutableStateOf("") }
    var attackRange by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        if (id == null) return@LaunchedEffect
        val data = viewModel.getWeapon(id) ?: return@LaunchedEffect
        name = data.name
        grade = data.grade
        damageType = data.damageType
        damage = data.damage.toString()
        attackSpeed = data.attackSpeed.toString()
        attackRange = data.attackRange.toString()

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
                        Text(text = stringResource(id = R.string.add_weapon))
                    else
                        Text(text = stringResource(id = R.string.edit_weapon))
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
                            viewModel.insert(name, grade, damageType, damage.toDouble(), attackSpeed.toDouble(), attackRange.toDouble())
                        } else {
                            viewModel.update(id,name,grade, damageType, damage.toDouble(), attackSpeed.toDouble(), attackRange.toDouble() )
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
        FormWeapon(
            name = name,
            onNameChange = {name = it},
            gradeOptions = gradeOptions,
            grade = grade,
            onGradeChange = {grade = it},
            damageOptions = damageOptions,
            damageType = damageType,
            onDamageTypeChange = {damageType = it},
            damage = damage,
            onDamageChange = {damage = it},
            attackSpeed = attackSpeed,
            onAttackSpeedChange = {attackSpeed = it},
            attackRange = attackRange,
            onAttackRangeChange = {attackRange = it},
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
fun DeleteAction(delete: () -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    IconButton({expanded = true }) {
        Icon(
            imageVector = Icons.Filled.MoreVert,
            contentDescription = stringResource(R.string.other),
            tint = MaterialTheme.colorScheme.primary
        )

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = {expanded = false}
        ) {
            DropdownMenuItem(
                text = {
                    Text(text = stringResource(id = R.string.delete))
                },
                onClick = {
                    expanded = false
                    delete()
                }
            )
        }
    }
}
@Composable
fun FormWeapon(
        name: String, onNameChange: (String) -> Unit,
        gradeOptions: List<String>,
        grade: String, onGradeChange: (String) -> Unit,
        damageOptions: List<String>,
        damageType: String, onDamageTypeChange: (String) -> Unit,
        damage: String, onDamageChange: (String) -> Unit,
        attackSpeed: String, onAttackSpeedChange: (String) -> Unit,
        attackRange: String, onAttackRangeChange: (String) -> Unit,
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
            value = damage,
            onValueChange = {onDamageChange(it)},
            label = {Text(text= stringResource(R.string.damage))},
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number,
                imeAction = ImeAction.Next
            ),
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = attackSpeed,
            onValueChange = {onAttackSpeedChange(it)},
            label = {Text(text= stringResource(R.string.attack_speed))},
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number,
                imeAction = ImeAction.Next
            ),
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = attackRange,
            onValueChange = {onAttackRangeChange(it)},
            label = {Text(text= stringResource(R.string.attack_range))},
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number,
                imeAction = ImeAction.Done
            ),
            modifier = Modifier.fillMaxWidth()
        )
        Row(
            modifier = Modifier.padding(top = 6.dp).border(1.dp, Color.Gray, RoundedCornerShape(4.dp)),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        )
        {
            Column(
                modifier = Modifier.padding(top = 6.dp),
            ) {
                Text(
                    text = stringResource(R.string.ego_grade) ,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(start = 45.dp)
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
            Column(
                modifier = Modifier.padding(top = 6.dp)
            ) {
                Text(
                    text = stringResource(R.string.damage_type) ,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(start = 10.dp)
                )
                damageOptions.forEach { text ->
                    DamageOption(
                        damageType = text,
                        isSelected = damageType== text,
                        modifier = Modifier.selectable(
                            selected = damageType == text,
                            onClick = {onDamageTypeChange(text)},
                            role = Role.RadioButton
                        ).weight(1f).padding(16.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun GradeOption(grade: String, isSelected: Boolean, modifier: Modifier) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(selected = isSelected, onClick = null)
        Text(
            text = grade,
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(start = 8.dp)
        )
    }
}

@Composable
fun DamageOption(damageType: String, isSelected: Boolean, modifier: Modifier) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(selected = isSelected, onClick = null)
        Text(
            text = damageType,
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(start = 8.dp)
        )
    }
}

@Preview(showBackground = true)
@Preview(uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
@Composable
fun WeaponScreenPreview() {
    AsesmenMobproTheme {
        WeaponScreen(rememberNavController())
    }
}
