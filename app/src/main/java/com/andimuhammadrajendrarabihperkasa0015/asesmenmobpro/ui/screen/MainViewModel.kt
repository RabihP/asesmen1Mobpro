package com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.ui.screen

import android.graphics.Bitmap
import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.model.Abnormality
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.network.AbnoApi
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.network.ApiStatus
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.ByteArrayOutputStream

class MainViewModel : ViewModel()  {
    var data = mutableStateOf(emptyList<Abnormality>())
        private set

    var status = MutableStateFlow(ApiStatus.LOADING)
        private set

    var errorMessage = mutableStateOf<String?>(null)
        private set

    fun retrieveData(){
        viewModelScope.launch( Dispatchers.IO ){
            status.value = ApiStatus.LOADING
            try {
                data.value = AbnoApi.service.getAbno()
                status.value = ApiStatus.SUCCESS
            } catch (e: Exception) {
                Log.d("MainViewModel", "Failure: ${e.message}")
                status.value = ApiStatus.FAILED
            }
        }
    }

    fun updateData(id: String, name: String, codeName: String, riskLevel: String, imageUrl: String, userId: String) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val updatedAbno = Abnormality(
                    id = id,
                    name = name,
                    codeName = codeName,
                    riskLevel = riskLevel,
                    imageUrl = imageUrl,
                    userId = userId
                )
                AbnoApi.service.updateAbno("eq.$id", updatedAbno)

                retrieveData()
            } catch (e: Exception) {
                Log.e("MainViewError", "Failure: ${e.message}")
            }
        }
    }

    fun saveData(userId: String, name: String, codeName: String, riskLevel: String, bitmap: Bitmap){
        viewModelScope.launch ( Dispatchers.IO ) {
            try {
                val imageName = "${name.replace(" ", "")}Portrait"
                val stream = ByteArrayOutputStream()
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, stream)
                val byteArray = stream.toByteArray()
                val requestBody = byteArray.toRequestBody("image/png".toMediaTypeOrNull())
                val body = MultipartBody.Part.createFormData(
                    "image", imageName , requestBody
                )
                AbnoApi.service.uploadImage("$imageName.png",body)

                val newAbnormality = Abnormality(
                    id = null,
                    name = name,
                    codeName = codeName,
                    riskLevel = riskLevel,
                    userId = userId,
                    imageUrl = imageName
                )
                AbnoApi.service.postAbno(newAbnormality)

                retrieveData()
            } catch (e: Exception) {
                Log.d("MainViewModel", "Failure: ${e.message}")
                errorMessage.value = "Error: ${e.message}"
            }
        }
    }

    fun deleteData(id: String?, imageUrl: String?) {
        viewModelScope.launch (Dispatchers.IO){
            try{
                AbnoApi.service.deleteImage("$imageUrl.png")
                AbnoApi.service.deleteAbno("eq.$id")
                retrieveData()
            } catch (e: Exception) {
                Log.d("MainViewModel", "Failure: ${e.message}")
                errorMessage.value = "Error: ${e.message}"
            }
        }
    }

    fun clearMessage() { errorMessage.value = null}
}