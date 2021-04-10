package com.simonmatthias.swellyfee.data.model

import android.os.Parcel
import android.os.Parcelable
import com.google.firebase.auth.FirebaseUser

data class FirebaseUserWrapper(val user: FirebaseUser?) :Parcelable {
    constructor(parcel: Parcel) : this(parcel.readParcelable(FirebaseUser::class.java.classLoader)) {
    }

    fun isNull(): Boolean = user == null;
    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeParcelable(user, flags)
    }

    override fun describeContents(): Int {
        return 0
    }

    companion object CREATOR : Parcelable.Creator<FirebaseUserWrapper> {
        override fun createFromParcel(parcel: Parcel): FirebaseUserWrapper {
            return FirebaseUserWrapper(parcel)
        }

        override fun newArray(size: Int): Array<FirebaseUserWrapper?> {
            return arrayOfNulls(size)
        }
    }
}