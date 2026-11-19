package com.android.internal.location;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class ProviderProperties implements Parcelable {
    public static final Parcelable.Creator<ProviderProperties> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f1003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f1004b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f1005c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f1006d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f1007e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f1008f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f1009g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f1010h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f1011i;

    public static class a implements Parcelable.Creator<ProviderProperties> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ProviderProperties createFromParcel(Parcel parcel) {
            return new ProviderProperties(parcel.readInt() == 1, parcel.readInt() == 1, parcel.readInt() == 1, parcel.readInt() == 1, parcel.readInt() == 1, parcel.readInt() == 1, parcel.readInt() == 1, parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ProviderProperties[] newArray(int i2) {
            return new ProviderProperties[i2];
        }
    }

    public ProviderProperties(boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, int i2, int i3) {
        this.f1003a = z2;
        this.f1004b = z3;
        this.f1005c = z4;
        this.f1006d = z5;
        this.f1007e = z6;
        this.f1008f = z7;
        this.f1009g = z8;
        this.f1010h = i2;
        this.f1011i = i3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.f1003a ? 1 : 0);
        parcel.writeInt(this.f1004b ? 1 : 0);
        parcel.writeInt(this.f1005c ? 1 : 0);
        parcel.writeInt(this.f1006d ? 1 : 0);
        parcel.writeInt(this.f1007e ? 1 : 0);
        parcel.writeInt(this.f1008f ? 1 : 0);
        parcel.writeInt(this.f1009g ? 1 : 0);
        parcel.writeInt(this.f1010h);
        parcel.writeInt(this.f1011i);
    }
}
