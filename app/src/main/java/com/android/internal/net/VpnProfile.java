package com.android.internal.net;

import android.net.ProxyProperties;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class VpnProfile implements Cloneable, Parcelable {
    public static final Parcelable.Creator<VpnProfile> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f1033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1034c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f1035d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f1036e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f1037f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f1038g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f1039h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f1040i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1041j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f1042k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f1043l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f1044m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f1045n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f1046o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f1047p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f1048q;

    public static class a implements Parcelable.Creator<VpnProfile> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public VpnProfile createFromParcel(Parcel parcel) {
            return new VpnProfile(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public VpnProfile[] newArray(int i2) {
            return new VpnProfile[i2];
        }
    }

    public VpnProfile(Parcel parcel) {
        this.f1033b = ProxyProperties.LOCAL_EXCL_LIST;
        this.f1034c = 0;
        this.f1035d = ProxyProperties.LOCAL_EXCL_LIST;
        this.f1036e = ProxyProperties.LOCAL_EXCL_LIST;
        this.f1037f = ProxyProperties.LOCAL_EXCL_LIST;
        this.f1038g = ProxyProperties.LOCAL_EXCL_LIST;
        this.f1039h = ProxyProperties.LOCAL_EXCL_LIST;
        this.f1040i = ProxyProperties.LOCAL_EXCL_LIST;
        this.f1041j = true;
        this.f1042k = ProxyProperties.LOCAL_EXCL_LIST;
        this.f1043l = ProxyProperties.LOCAL_EXCL_LIST;
        this.f1044m = ProxyProperties.LOCAL_EXCL_LIST;
        this.f1045n = ProxyProperties.LOCAL_EXCL_LIST;
        this.f1046o = ProxyProperties.LOCAL_EXCL_LIST;
        this.f1047p = ProxyProperties.LOCAL_EXCL_LIST;
        this.f1048q = false;
        this.f1032a = parcel.readString();
        this.f1033b = parcel.readString();
        this.f1034c = parcel.readInt();
        this.f1035d = parcel.readString();
        this.f1036e = parcel.readString();
        this.f1037f = parcel.readString();
        this.f1038g = parcel.readString();
        this.f1039h = parcel.readString();
        this.f1040i = parcel.readString();
        this.f1041j = parcel.readInt() != 0;
        this.f1042k = parcel.readString();
        this.f1043l = parcel.readString();
        this.f1044m = parcel.readString();
        this.f1045n = parcel.readString();
        this.f1046o = parcel.readString();
        this.f1047p = parcel.readString();
        this.f1048q = parcel.readInt() != 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f1032a);
        parcel.writeString(this.f1033b);
        parcel.writeInt(this.f1034c);
        parcel.writeString(this.f1035d);
        parcel.writeString(this.f1036e);
        parcel.writeString(this.f1037f);
        parcel.writeString(this.f1038g);
        parcel.writeString(this.f1039h);
        parcel.writeString(this.f1040i);
        parcel.writeInt(this.f1041j ? 1 : 0);
        parcel.writeString(this.f1042k);
        parcel.writeString(this.f1043l);
        parcel.writeString(this.f1044m);
        parcel.writeString(this.f1045n);
        parcel.writeString(this.f1046o);
        parcel.writeString(this.f1047p);
        parcel.writeInt(this.f1048q ? 1 : 0);
    }
}
