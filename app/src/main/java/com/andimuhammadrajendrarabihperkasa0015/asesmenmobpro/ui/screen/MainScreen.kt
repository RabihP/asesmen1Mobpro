package com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.ui.screen

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DividerDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.R
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.model.Equipment
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.model.Logo
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.model.MainViewModel
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.navigation.Screen
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.ui.theme.AsesmenMobproTheme
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.util.SettingsDataStore
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.util.ViewModelFactory
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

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
    val dataStore = SettingsDataStore(LocalContext.current)
    val showList by dataStore.layoutFlow.collectAsState(true)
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
                    IconButton(onClick = {
                        CoroutineScope(Dispatchers.IO).launch {
                            dataStore.saveLayout(!showList)
                        }
                    }) {
                        Icon(
                            painter = painterResource(
                                if (showList) R.drawable.outline_grid_view_24
                                else    R.drawable.outline_lists_24
                            ),
                            contentDescription = stringResource(
                                if (showList) R.string.grid
                                else R.string.list
                            ),
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                    IconButton(onClick = { navController.navigate(Screen.Info.route) }) {
                        Icon(
                            imageVector = Icons.Outlined.Info,
                            contentDescription = stringResource(R.string.ego_info),
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            MoreAction(navController)
        }
    ){
        innerPadding-> MainScreenContent(logo[0], Modifier.padding(innerPadding), navController,showList)
    }
}

@Composable
fun MainScreenContent(logo: Logo , modifier: Modifier= Modifier, navController: NavHostController, showList: Boolean) {
    val context = LocalContext.current
    val factory = ViewModelFactory(context)
    val viewModel: MainViewModel = viewModel(factory = factory)
    val armorData by viewModel.armorData.collectAsState()
    val weaponData by viewModel.weaponData.collectAsState()
    val equipmentData = armorData + weaponData

    if (equipmentData.isEmpty()) {
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = logo.imageResId),
                contentDescription = stringResource(R.string.lc_logo, logo.nama),
                modifier = Modifier.fillMaxWidth()
            )
            Text(text = stringResource(id = R.string.intro))
            Text(text = stringResource(id = R.string.list_empty))
        }
    } else {
        if (showList) {
            LazyColumn(
                modifier = modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = 84.dp)
            ) {
                items(equipmentData) {
                    ListItem(equipment = it) {
                        if (it.type) {
                            navController.navigate(Screen.EditArmor.withId(it.id))
                        } else {
                            navController.navigate(Screen.EditWeapon.withId(it.id))
                        }
                    }
                    HorizontalDivider()
                }
            }
        } else {
            LazyVerticalStaggeredGrid(
                modifier = modifier.fillMaxSize(),
                columns = StaggeredGridCells.Fixed(2),
                verticalItemSpacing = 8.dp,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(8.dp, 8.dp, 8.dp, 84.dp)
            ) {
                items(equipmentData) {
                    GridItem(equipment = it) {
                        if (it.type) {
                            navController.navigate(Screen.EditArmor.withId(it.id))
                        } else {
                            navController.navigate(Screen.EditWeapon.withId(it.id))
                        }
                    }
                }
            }
        }
    }
}
    @Composable
    fun MoreAction(navController: NavHostController) {
        var expanded by remember { mutableStateOf(false) }
        FloatingActionButton(
            { expanded = true }
        ) {
            Icon(
                imageVector = Icons.Filled.Add,
                contentDescription = stringResource(R.string.add_equipment),
                tint = MaterialTheme.colorScheme.primary
            )
            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                DropdownMenuItem(
                    text = {
                        Text(text = stringResource(id = R.string.add_weapon))
                    },
                    onClick = {
                        navController.navigate(Screen.Weapon.route)
                    }
                )
                DropdownMenuItem(
                    text = {
                        Text(text = stringResource(id = R.string.add_armor))
                    },
                    onClick = {
                        navController.navigate(Screen.Armor.route)
                    }
                )
            }
        }
    }

@Composable
fun GridItem(equipment: Equipment, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable { onClick() },
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface,
        ),
        border = BorderStroke(1.dp, DividerDefaults.color)
    ) {
        Column(
            modifier = Modifier.padding(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(
                text = equipment.grade,
                fontWeight = FontWeight.Bold
            )
            if (equipment.type) {
                Text(
                    text = "Armor"
                )
            } else {
                Text(
                    text = "Weapon"
                )
            }
            Text(
                text = equipment.name,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Text(
                text = equipment.creationDate,
            )
        }
    }
}


@Composable
fun ListItem(equipment: Equipment, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .clickable { onClick() },
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = equipment.grade,
            fontWeight = FontWeight.Bold
        )
        if (equipment.type) {
            Text(
                text = "Armor"
            )
        } else {
            Text(
                text = "Weapon"
            )
        }
        Text(
            text = equipment.name,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            text = equipment.creationDate,
        )
    }
}

@Preview(showBackground = true)
@Preview(uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
@Composable
fun ScreenPreview() {
    AsesmenMobproTheme {
        MainScreen(rememberNavController())
    }
}