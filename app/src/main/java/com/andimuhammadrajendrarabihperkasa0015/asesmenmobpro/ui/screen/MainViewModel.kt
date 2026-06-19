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

    fun retrieveData(userId: String){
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

    fun retrieveDataId(abnoId: String){
        viewModelScope.launch( Dispatchers.IO ){
            status.value = ApiStatus.LOADING
            try {
                data.value = AbnoApi.service.getAbnoId(abnoId)
                status.value = ApiStatus.SUCCESS
            } catch (e: Exception) {
                Log.d("MainViewModel", "Failure: ${e.message}")
                status.value = ApiStatus.FAILED
            }
        }
    }

    fun updateData(id: String, name: String, code_name: String, risk_level: String, image_url: String, user_id: String) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val updatedAbno = Abnormality(
                    id = id,
                    name = name,
                    code_name = code_name,
                    risk_level = risk_level,
                    image_url = image_url,
                    user_id = user_id
                )
                AbnoApi.service.updateAbno("eq.$id", updatedAbno)

                retrieveData(user_id)
            } catch (e: Exception) {
                Log.e("MainViewError", "Failure: ${e.message}")
            }
        }
    }

    fun saveData(userId: String, name: String, code_name: String, risk_level: String, bitmap: Bitmap){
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
                    code_name = code_name,
                    risk_level = risk_level,
                    user_id = userId,
                    image_url = imageName
                )
                AbnoApi.service.postAbno(newAbnormality)

                retrieveData(userId)
            } catch (e: Exception) {
                Log.d("MainViewModel", "Failure: ${e.message}")
                errorMessage.value = "Error: ${e.message}"
            }
        }
    }

    fun deleteData(id: String?, image_url: String?, userId: String) {
        viewModelScope.launch (Dispatchers.IO){
            try{
                AbnoApi.service.deleteImage("$image_url.png")
                AbnoApi.service.deleteAbno("eq.$id")
                retrieveData(userId)
            } catch (e: Exception) {
                Log.d("MainViewModel", "Failure: ${e.message}")
                errorMessage.value = "Error: ${e.message}"
            }
        }
    }

    fun clearMessage() { errorMessage.value = null}
}