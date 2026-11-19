package com.android.internal.net;

import android.app.PendingIntent;
import android.content.Intent;
import android.net.LinkAddress;
import android.net.RouteInfo;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class VpnConfig implements Parcelable {
    public static final Parcelable.Creator<VpnConfig> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f1021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f1022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f1023c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List<String> f1027g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List<String> f1028h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PendingIntent f1029i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f1031k;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1024d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List<LinkAddress> f1025e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List<RouteInfo> f1026f = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f1030j = -1;

    public static class a implements Parcelable.Creator<VpnConfig> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public VpnConfig createFromParcel(Parcel parcel) {
            VpnConfig vpnConfig = new VpnConfig();
            vpnConfig.f1021a = parcel.readString();
            vpnConfig.f1022b = parcel.readString();
            vpnConfig.f1023c = parcel.readString();
            vpnConfig.f1024d = parcel.readInt();
            parcel.readTypedList(vpnConfig.f1025e, LinkAddress.CREATOR);
            parcel.readTypedList(vpnConfig.f1026f, RouteInfo.CREATOR);
            vpnConfig.f1027g = parcel.createStringArrayList();
            vpnConfig.f1028h = parcel.createStringArrayList();
            vpnConfig.f1029i = (PendingIntent) parcel.readParcelable(null);
            vpnConfig.f1030j = parcel.readLong();
            vpnConfig.f1031k = parcel.readInt() != 0;
            return vpnConfig;
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public VpnConfig[] newArray(int i2) {
            return new VpnConfig[i2];
        }
    }

    public static Intent a() {
        Intent intent = new Intent();
        intent.setClassName("com.android.vpndialogs", "com.android.vpndialogs.ConfirmDialog");
        return intent;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f1021a);
        parcel.writeString(this.f1022b);
        parcel.writeString(this.f1023c);
        parcel.writeInt(this.f1024d);
        parcel.writeTypedList(this.f1025e);
        parcel.writeTypedList(this.f1026f);
        parcel.writeStringList(this.f1027g);
        parcel.writeStringList(this.f1028h);
        parcel.writeParcelable(this.f1029i, i2);
        parcel.writeLong(this.f1030j);
        parcel.writeInt(this.f1031k ? 1 : 0);
    }
}
