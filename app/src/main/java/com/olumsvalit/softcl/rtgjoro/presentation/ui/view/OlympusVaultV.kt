package com.olumsvalit.softcl.rtgjoro.presentation.ui.view

import android.content.DialogInterface
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.webkit.CookieManager
import android.webkit.ValueCallback
import android.widget.FrameLayout
import androidx.activity.OnBackPressedCallback
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.olumsvalit.softcl.rtgjoro.presentation.app.OlympusVaultApplication
import com.olumsvalit.softcl.rtgjoro.presentation.ui.load.OlympusVaultLoadFragment
import org.koin.android.ext.android.inject

class OlympusVaultV : Fragment(){

    private lateinit var olympusVaultPhoto: Uri
    private var olympusVaultFilePathFromChrome: ValueCallback<Array<Uri>>? = null

    private val olympusVaultTakeFile: ActivityResultLauncher<PickVisualMediaRequest> = registerForActivityResult(ActivityResultContracts.PickVisualMedia()) {
        olympusVaultFilePathFromChrome?.onReceiveValue(arrayOf(it ?: Uri.EMPTY))
        olympusVaultFilePathFromChrome = null
    }

    private val olympusVaultTakePhoto: ActivityResultLauncher<Uri> = registerForActivityResult(ActivityResultContracts.TakePicture()) {
        if (it) {
            olympusVaultFilePathFromChrome?.onReceiveValue(arrayOf(olympusVaultPhoto))
            olympusVaultFilePathFromChrome = null
        } else {
            olympusVaultFilePathFromChrome?.onReceiveValue(null)
            olympusVaultFilePathFromChrome = null
        }
    }

    private val olympusVaultDataStore by activityViewModels<OlympusVaultDataStore>()


    private val olympusVaultViFun by inject<OlympusVaultViFun>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(OlympusVaultApplication.OLYMPUS_VAULT_MAIN_TAG, "Fragment onCreate")
        CookieManager.getInstance().setAcceptCookie(true)
        requireActivity().onBackPressedDispatcher.addCallback(this,
            object : OnBackPressedCallback(true) {
                override fun handleOnBackPressed() {
                    if (olympusVaultDataStore.olympusVaultView.canGoBack()) {
                        olympusVaultDataStore.olympusVaultView.goBack()
                        Log.d(OlympusVaultApplication.OLYMPUS_VAULT_MAIN_TAG, "WebView can go back")
                    } else if (olympusVaultDataStore.olympusVaultViList.size > 1) {
                        Log.d(OlympusVaultApplication.OLYMPUS_VAULT_MAIN_TAG, "WebView can`t go back")
                        olympusVaultDataStore.olympusVaultViList.removeAt(olympusVaultDataStore.olympusVaultViList.lastIndex)
                        Log.d(OlympusVaultApplication.OLYMPUS_VAULT_MAIN_TAG, "WebView list size ${olympusVaultDataStore.olympusVaultViList.size}")
                        olympusVaultDataStore.olympusVaultView.destroy()
                        val previousWebView = olympusVaultDataStore.olympusVaultViList.last()
                        olympusVaultAttachWebViewToContainer(previousWebView)
                        olympusVaultDataStore.olympusVaultView = previousWebView
                    }
                }

            })
    }


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        if (olympusVaultDataStore.olympusVaultIsFirstCreate) {
            olympusVaultDataStore.olympusVaultIsFirstCreate = false
            olympusVaultDataStore.olympusVaultContainerView = FrameLayout(requireContext()).apply {
                layoutParams = ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT
                )
                id = View.generateViewId()
            }
            return olympusVaultDataStore.olympusVaultContainerView
        } else {
            return olympusVaultDataStore.olympusVaultContainerView
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        Log.d(OlympusVaultApplication.OLYMPUS_VAULT_MAIN_TAG, "onViewCreated")
        if (olympusVaultDataStore.olympusVaultViList.isEmpty()) {
            olympusVaultDataStore.olympusVaultView = OlympusVaultVi(requireContext(), object :
                OlympusVaultCallBack {
                override fun olympusVaultHandleCreateWebWindowRequest(olympusVaultVi: OlympusVaultVi) {
                    olympusVaultDataStore.olympusVaultViList.add(olympusVaultVi)
                    Log.d(OlympusVaultApplication.OLYMPUS_VAULT_MAIN_TAG, "WebView list size = ${olympusVaultDataStore.olympusVaultViList.size}")
                    Log.d(OlympusVaultApplication.OLYMPUS_VAULT_MAIN_TAG, "CreateWebWindowRequest")
                    olympusVaultDataStore.olympusVaultView = olympusVaultVi
                    olympusVaultVi.olympusVaultSetFileChooserHandler { callback ->
                        olympusVaultHandleFileChooser(callback)
                    }
                    olympusVaultAttachWebViewToContainer(olympusVaultVi)
                }

            }, olympusVaultWindow = requireActivity().window).apply {
                olympusVaultSetFileChooserHandler { callback ->
                    olympusVaultHandleFileChooser(callback)
                }
            }
            olympusVaultDataStore.olympusVaultView.olympusVaultFLoad(arguments?.getString(
                OlympusVaultLoadFragment.OLYMPUS_VAULT_D) ?: "")
//            ejvview.fLoad("www.google.com")
            olympusVaultDataStore.olympusVaultViList.add(olympusVaultDataStore.olympusVaultView)
            olympusVaultAttachWebViewToContainer(olympusVaultDataStore.olympusVaultView)
        } else {
            olympusVaultDataStore.olympusVaultViList.forEach { webView ->
                webView.olympusVaultSetFileChooserHandler { callback ->
                    olympusVaultHandleFileChooser(callback)
                }
            }
            olympusVaultDataStore.olympusVaultView = olympusVaultDataStore.olympusVaultViList.last()

            olympusVaultAttachWebViewToContainer(olympusVaultDataStore.olympusVaultView)
        }
        Log.d(OlympusVaultApplication.OLYMPUS_VAULT_MAIN_TAG, "WebView list size = ${olympusVaultDataStore.olympusVaultViList.size}")
    }

    private fun olympusVaultHandleFileChooser(callback: ValueCallback<Array<Uri>>?) {
        Log.d(OlympusVaultApplication.OLYMPUS_VAULT_MAIN_TAG, "handleFileChooser called, callback: ${callback != null}")

        olympusVaultFilePathFromChrome = callback

        val listItems: Array<out String> = arrayOf("Select from file", "To make a photo")
        val listener = DialogInterface.OnClickListener { _, which ->
            when (which) {
                0 -> {
                    Log.d(OlympusVaultApplication.OLYMPUS_VAULT_MAIN_TAG, "Launching file picker")
                    olympusVaultTakeFile.launch(
                        PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                    )
                }
                1 -> {
                    Log.d(OlympusVaultApplication.OLYMPUS_VAULT_MAIN_TAG, "Launching camera")
                    olympusVaultPhoto = olympusVaultViFun.olympusVaultSavePhoto()
                    olympusVaultTakePhoto.launch(olympusVaultPhoto)
                }
            }
        }

        AlertDialog.Builder(requireContext())
            .setTitle("Choose a method")
            .setItems(listItems, listener)
            .setCancelable(true)
            .setOnCancelListener {
                Log.d(OlympusVaultApplication.OLYMPUS_VAULT_MAIN_TAG, "File chooser canceled")
                callback?.onReceiveValue(null)
                olympusVaultFilePathFromChrome = null
            }
            .create()
            .show()
    }

    private fun olympusVaultAttachWebViewToContainer(w: OlympusVaultVi) {
        olympusVaultDataStore.olympusVaultContainerView.post {
            (w.parent as? ViewGroup)?.removeView(w)
            olympusVaultDataStore.olympusVaultContainerView.removeAllViews()
            olympusVaultDataStore.olympusVaultContainerView.addView(w)
        }
    }


}