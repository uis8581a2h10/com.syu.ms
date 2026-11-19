package com.android.fmradio;

import android.bluetooth.BluetoothClass;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f712e = new a(8750, 10800, 20);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f713f = new a(8750, 10800, 5);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f714g = new a(6500, 7400, 3);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f715h = new a(8750, 10800, 10);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f716i = new a(8750, 10800, 10);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f717j = new a(BluetoothClass.Device.PHONE_CORDLESS, 1620, 10);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f718k = new a(BluetoothClass.Device.PHONE_CORDLESS, 1620, 9);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f721c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f722d;

    /* JADX INFO: renamed from: com.android.fmradio.a$a, reason: collision with other inner class name */
    public static class C0017a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public a f723a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public a f724b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public a f725c = new a(0, 0, 0);

        public C0017a(a aVar, a aVar2) {
            this.f723a = aVar;
            this.f724b = aVar2;
        }
    }

    public a(int i2, int i3, int i4) {
        this.f719a = i2;
        this.f720b = i3;
        this.f721c = i4;
        this.f722d = i4 == 0 ? 0 : (int) (((i3 - i2) / i4) + 0.5f);
    }

    public boolean a(int i2) {
        return i2 >= this.f719a && i2 <= this.f720b;
    }

    public boolean b() {
        return this.f719a >= 0 && this.f720b > 0 && this.f721c > 0;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof a)) {
            return super.equals(obj);
        }
        a aVar = (a) obj;
        return aVar.f719a == this.f719a && aVar.f720b == this.f720b && aVar.f721c == this.f721c;
    }

    public String toString() {
        return String.format("FmRang [min: %d, max: %d, step: %d]", Integer.valueOf(this.f719a), Integer.valueOf(this.f720b), Integer.valueOf(this.f721c));
    }
}
