package com.example.pertemuan12.uicontroller.route

import com.example.pertemuan12.R

object DestinasiEdit : DestinasiNavigasi {
    override val route = "edit_entry/{id}"
    override val titleRes = R.string.edit_siswa

    const val ARG_ID = "id"
}
