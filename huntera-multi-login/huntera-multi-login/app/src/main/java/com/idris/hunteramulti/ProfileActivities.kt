package com.idris.hunteramulti

// Each class below maps 1:1 to an <activity> entry in AndroidManifest.xml
// with its own android:process value (:acc1 .. :acc4). Different process =
// different WebView data directory suffix (set in HunteraApp) = independent,
// persistent Huntera login per slot.

class ProfileActivity : BaseProfileActivity() {
    override fun profileLabel() = "Huntera - Conta 1"
}

class ProfileActivity2 : BaseProfileActivity() {
    override fun profileLabel() = "Huntera - Conta 2"
}

class ProfileActivity3 : BaseProfileActivity() {
    override fun profileLabel() = "Huntera - Conta 3"
}

class ProfileActivity4 : BaseProfileActivity() {
    override fun profileLabel() = "Huntera - Conta 4"
}
