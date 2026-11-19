package com.android.internal.statusbar;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.UserHandle;

/* JADX INFO: loaded from: classes.dex */
public class StatusBarIcon implements Parcelable {
    public static final Parcelable.Creator<StatusBarIcon> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f1243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public UserHandle f1244b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1245c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1246d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1247e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1248f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public CharSequence f1249g;

    public static class a implements Parcelable.Creator<StatusBarIcon> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public StatusBarIcon createFromParcel(Parcel parcel) {
            return new StatusBarIcon(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public StatusBarIcon[] newArray(int i2) {
            return new StatusBarIcon[i2];
        }
    }

    public StatusBarIcon(String str, UserHandle userHandle, int i2, int i3, int i4, CharSequence charSequence) {
        this.f1243a = str;
        this.f1244b = userHandle;
        this.f1245c = i2;
        this.f1246d = i3;
        this.f1248f = i4;
        this.f1249g = charSequence;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public StatusBarIcon clone() {
        StatusBarIcon statusBarIcon = new StatusBarIcon(this.f1243a, this.f1244b, this.f1245c, this.f1246d, this.f1248f, this.f1249g);
        statusBarIcon.f1247e = this.f1247e;
        return statusBarIcon;
    }

    public void b(Parcel parcel) {
        this.f1243a = parcel.readString();
        this.f1244b = (UserHandle) parcel.readParcelable(null);
        this.f1245c = parcel.readInt();
        this.f1246d = parcel.readInt();
        this.f1247e = parcel.readInt() != 0;
        this.f1248f = parcel.readInt();
        this.f1249g = parcel.readCharSequence();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "StatusBarIcon(pkg=" + this.f1243a + "user=" + this.f1244b.getIdentifier() + " id=0x" + Integer.toHexString(this.f1245c) + " level=" + this.f1246d + " visible=" + this.f1247e + " num=" + this.f1248f + " )";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f1243a);
        parcel.writeParcelable(this.f1244b, 0);
        parcel.writeInt(this.f1245c);
        parcel.writeInt(this.f1246d);
        parcel.writeInt(this.f1247e ? 1 : 0);
        parcel.writeInt(this.f1248f);
        parcel.writeCharSequence(this.f1249g);
    }

    public StatusBarIcon(Parcel parcel) {
        b(parcel);
    }
}
