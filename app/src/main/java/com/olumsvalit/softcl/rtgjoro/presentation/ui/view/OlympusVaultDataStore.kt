package com.olumsvalit.softcl.rtgjoro.presentation.ui.view

import android.annotation.SuppressLint
import android.widget.FrameLayout
import androidx.lifecycle.ViewModel

class OlympusVaultDataStore : ViewModel(){
    val olympusVaultViList: MutableList<OlympusVaultVi> = mutableListOf()
    var olympusVaultIsFirstCreate = true
    @SuppressLint("StaticFieldLeak")
    lateinit var olympusVaultContainerView: FrameLayout
    @SuppressLint("StaticFieldLeak")
    lateinit var olympusVaultView: OlympusVaultVi

}