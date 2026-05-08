package com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.ui.screen

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.navigation.Screen
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.R
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.model.Logo
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.ui.theme.AsesmenMobproTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AsesmenMobproTheme {
                    MainScreen(rememberNavController())
                }
            }
        }
    }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(navController: NavHostController){
    val logo = listOf(
        Logo("LobCorpWideLogo", R.drawable.lob_corp_logo_wide)
    )
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = stringResource(R.string.app_name))
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.errorContainer,
                    titleContentColor = MaterialTheme.colorScheme.onBackground
                ),
                actions = {
                    IconButton(onClick = { navController.navigate(Screen.Info.route) }) {
                        Icon(
                            imageVector = Icons.Outlined.Info,
                            contentDescription = stringResource(R.string.fear_level_info),
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            )
        }
    ){
        innerPadding-> MainScreenContent(logo[0], Modifier.padding(innerPadding))
    }
}

@Composable
fun MainScreenContent(logo: Logo , modifier: Modifier= Modifier){
    var sanity by rememberSaveable { mutableStateOf("") }
    var sanityErr by rememberSaveable { mutableStateOf(false) }

    val agentLvlOpt = listOf(
        stringResource(R.string.one),
        stringResource(R.string.two),
        stringResource(R.string.three),
        stringResource(R.string.four),
        stringResource(R.string.five),
    )
    var agentLvl by rememberSaveable { mutableStateOf(agentLvlOpt[0]) }

    val riskLvlOpt = listOf(
        stringResource(R.string.zayin),
        stringResource(R.string.teth),
        stringResource(R.string.he),
        stringResource(R.string.waw),
        stringResource(R.string.aleph),
    )
    var riskLvl by rememberSaveable { mutableStateOf(riskLvlOpt[0]) }

    var riskVal by rememberSaveable { mutableIntStateOf(0) }
    var fearLvl by rememberSaveable { mutableIntStateOf(0) }

    var sanityResult by rememberSaveable { mutableFloatStateOf(-1f) }

    val context = LocalContext.current

    Column(
        modifier = modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id=logo.imageResId),
            contentDescription =stringResource(R.string.lc_logo,logo.nama),
            modifier = Modifier.fillMaxWidth()
        )
        Text(
            text = stringResource(R.string.intro) ,
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = sanity,
            onValueChange = {sanity = it},
            label = {Text(text = stringResource(R.string.sp_points))},
            trailingIcon = {IconPicker(sanityErr, "Int")},
            supportingText = {ErrorHint(sanityErr)},
            isError = sanityErr,
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number,
                imeAction = ImeAction.Next
            ),
            modifier = modifier.fillMaxWidth()
        )
        Row(
            modifier = Modifier.padding(top = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(60.dp),
        ) {
            Column(
                modifier = Modifier,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = stringResource(R.string.agent_level) ,
                    style = MaterialTheme.typography.bodyMedium
                )
                agentLvlOpt.forEach { text ->
                    RadioOption(
                        label = text,
                        isSelected = agentLvl == text,
                        modifier = Modifier.selectable(
                            selected = agentLvl == text,
                            onClick = {agentLvl = text},
                            role = Role.RadioButton
                        )
                    )
                }
            }
            Column(
                modifier = Modifier,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = stringResource(R.string.risk_level) ,
                    style = MaterialTheme.typography.bodyMedium
                )
                riskLvlOpt.forEach { text ->
                    RadioOption(
                        label = text,
                        isSelected = riskLvl == text,
                        modifier = Modifier.selectable(
                            selected = riskLvl == text,
                            onClick = {riskLvl = text},
                            role = Role.RadioButton
                        )
                    )
                }
            }
        }
        Row(
            modifier = Modifier.padding(top = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(60.dp),
        ) {
            Button(
                onClick = {
                    sanityErr = (sanity== "" || sanity == "0")
                    if (sanityErr) return@Button

                    riskVal = getRiskVal(riskLvl)
                    fearLvl = agentLvl.toInt()-riskVal
                    sanityResult = getSanity(sanity.toFloat(),fearLvl.toFloat())
                },
                modifier = Modifier.padding(top = 8.dp),
                contentPadding = PaddingValues(horizontal = 32.dp,  vertical = 16.dp)
            ) {
                Text(text = stringResource(R.string.calculate))
            }
            Button(
                onClick = {
                    sanity = ""
                    sanityResult = -1f
                },
                modifier = Modifier.padding(top = 8.dp),
                contentPadding = PaddingValues(horizontal = 32.dp, vertical = 16.dp)
            ) {
                Text(text = stringResource(R.string.reset))
            }
        }

        if(sanityResult >= 0f)
        {
            val message = stringResource(R.string.message,sanityResult)
            HorizontalDivider(
                modifier = Modifier.padding(vertical = 8.dp),
                thickness = 1.dp
            )
            Text(
                text = stringResource(R.string.sanity_result,sanityResult),
                style = MaterialTheme.typography.titleLarge
            )
            Button(
                onClick = { shareData(context,message) },
                modifier = Modifier.padding(top = 8.dp),
                contentPadding = PaddingValues(horizontal = 32.dp, vertical = 16.dp)
            ) {
                Text(text = stringResource(R.string.share))
            }

        }
    }
}
private fun getRiskVal(riskLevel: String):Int{
    return when (riskLevel) {
        "ZAYIN" -> {
            1
        }
        "TETH" -> {
            2
        }
        "HE" -> {
            3
        }
        "WAW" -> {
            4
        }
        "ALEPH" -> {
            5
        }
        else -> {
            0
        }
    }
}

private fun getSanity(sanity: Float, fearLevel: Float): Float{
    return when (fearLevel){
        -4f -> {
            sanity * 0f
        }
        -3f -> {
            sanity * 0.4f
        }
        -2f -> {
            sanity * 0.7f
        }
        -1f -> {
            sanity * 0.9f
        }else ->{
            sanity
        }
    }
}
private fun shareData(context: Context, message: String){
    val shareIntent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, message)
    }
    if(shareIntent.resolveActivity(context.packageManager) != null){
        context.startActivity(shareIntent)
    }
}

@Composable
fun RadioOption(label: String, isSelected: Boolean, modifier: Modifier){
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(selected = isSelected, onClick = null)
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(start = 8.dp)
        )
    }
}
@Composable
fun IconPicker(isError: Boolean, unit: String){
    if (isError){
        Icon(imageVector = Icons.Filled.Warning, contentDescription = null)
    }else{
        Text(text = unit)
    }
}

@Composable
fun ErrorHint(isError: Boolean){
    if (isError){
        Text(text=stringResource(R.string.input_invalid))
    }
}

@Preview(showBackground = true)
@Composable
fun ScreenPreview() {
    AsesmenMobproTheme {
        MainScreen(rememberNavController())
    }
}