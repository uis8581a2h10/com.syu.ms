package k0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class il extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6574b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f6578f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6575c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f6576d = {new int[]{4, 5}, new int[]{5, 6}, new int[]{16, 0}, new int[]{17, 34}, new int[]{18, 35}, new int[]{19, 32}, new int[]{20, 33}, new int[]{21, 34}, new int[]{22, 35}, new int[]{23, 32}, new int[]{24, 33}, new int[]{25, 30}, new int[]{26, 31}, new int[]{64, 31}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f6577e = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6579g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f6580h = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f6581i = new b();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(il.this.f6581i);
            il.this.f6579g = 5;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            il ilVar = il.this;
            int i2 = ilVar.f6579g - 1;
            ilVar.f6579g = i2;
            if (i2 > 0) {
                z.k.s(227, i.a.Theme_actionModeShareDrawable, 1, 113);
            } else {
                l0.b0.p0(ilVar.f6581i);
                il.this.f6579g = 5;
            }
        }
    }

    public class c extends BroadcastReceiver {
        public c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            Bundle extras = intent.getExtras();
            if (!"FOURCAMERA2_BROADCAST_RECV".equals(action) || extras == null) {
                return;
            }
            try {
                if (extras.getBoolean("Show")) {
                    il.this.f6577e = true;
                } else {
                    il.this.f6577e = false;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        public /* synthetic */ c(il ilVar, a aVar) {
            this();
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        ot otVar = this.f8513a;
        otVar.f8824a = null;
        otVar.f8828e = 1;
        otVar.f8829f = 0;
        otVar.f8832i = 0;
        otVar.f8835l = 0;
        otVar.f8830g = 0;
        otVar.f8838o = 0;
        u0.c.f17381m.a(this.f6580h, 1);
        this.f6578f = new c(this, null);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("FOURCAMERA2_BROADCAST_RECV");
        App.c().registerReceiver(this.f6578f, intentFilter);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 == 2) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            this.f6575c = b3 & 255;
            int i4 = 0;
            while (true) {
                iArr = this.f6576d;
                if (i4 >= iArr.length) {
                    break;
                }
                int i5 = this.f6575c;
                if (i5 == iArr[i4][0]) {
                    if (i5 == 0) {
                        break;
                    }
                    this.f6574b = i4;
                    break;
                }
                i4++;
            }
            int i6 = this.f6575c;
            if (i6 == 25) {
                for (int i7 = 0; i7 < (b4 & 255); i7++) {
                    l0.b0.l0(8, 0);
                }
                l0.b0.l0(8, 1);
                return;
            }
            if (i6 == 26) {
                for (int i8 = 0; i8 < (b4 & 255); i8++) {
                    l0.b0.l0(7, 0);
                }
                l0.b0.l0(7, 1);
                return;
            }
            if (i6 == 64) {
                if ((b4 & 255) == 1) {
                    if (this.f6577e) {
                        u0.d.b0(1);
                        return;
                    } else {
                        u0.d.b0(0);
                        return;
                    }
                }
                return;
            }
            int i9 = b4 & 255;
            if (i9 == 1) {
                if (i4 < iArr.length) {
                    l0.b0.l0(iArr[i4][1], 0);
                    return;
                }
                return;
            } else {
                if (i9 == 0) {
                    int i10 = this.f6574b;
                    if (i10 < iArr.length && i10 != 255) {
                        l0.b0.l0(iArr[i10][1], 1);
                    }
                    this.f6574b = 255;
                    return;
                }
                return;
            }
        }
        if (b2 != 3) {
            if (b2 != 113) {
                return;
            }
            st.M("Bagoo_" + ((bArr[i2 + 4] + 2000) & 255) + "_" + (bArr[i2 + 5] & 255) + "_" + (bArr[i2 + 6] & 255) + ".V" + ((int) bArr[i2 + 8]) + ((int) bArr[i2 + 9]) + ((int) bArr[i2 + 10]));
            return;
        }
        st.m(bArr[i2 + 5], 0, 128, true, 127);
        int i11 = i2 + 7;
        u0.d.R2(l0.c0.s1((bArr[i11] >> 0) & 3));
        u0.d.S2(l0.c0.s1((bArr[i11] >> 2) & 3));
        u0.d.T2(l0.c0.s1((bArr[i11] >> 4) & 3));
        u0.d.U2(l0.c0.s1((bArr[i11] >> 6) & 3));
        int i12 = i2 + 6;
        int i13 = (bArr[i12] >> 0) & 3;
        int i14 = (bArr[i12] >> 2) & 3;
        int i15 = (bArr[i12] >> 4) & 3;
        int i16 = (bArr[i12] >> 6) & 3;
        if (i13 == 0 && i14 == 0 && i15 == 0 && i16 == 0) {
            u0.d.C2(0);
        } else if ((l0.c0.f13057g != i13 || l0.c0.f13058h != i14 || l0.c0.f13059i != i15 || l0.c0.f13060j != i16) && u0.b.f17342o == 0) {
            u0.d.C2(1);
            l0.c0.f13061k = 4;
            l0.b0.b(l0.c0.f13062l);
        }
        l0.c0.f13057g = i13;
        l0.c0.f13058h = i14;
        l0.c0.f13059i = i15;
        l0.c0.f13060j = i16;
        u0.d.D2(l0.c0.s1(i13));
        u0.d.E2(l0.c0.s1(i14));
        u0.d.F2(l0.c0.s1(i15));
        u0.d.G2(l0.c0.s1(i16));
        int i17 = bArr[i2 + 8] & 255;
        if (pt.W == 0) {
            st.z0(1, (i17 >> 0) & 1);
            st.z0(2, (i17 >> 1) & 1);
        } else {
            st.z0(1, (i17 >> 1) & 1);
            st.z0(2, (i17 >> 0) & 1);
        }
        st.z0(4, (i17 >> 3) & 1);
        st.z0(3, (i17 >> 2) & 1);
        st.z0(5, (i17 >> 4) & 1);
        st.z0(0, (i17 >> 5) & 1);
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f6580h);
        l0.b0.p0(this.f6581i);
        if (this.f6578f != null) {
            App.c().unregisterReceiver(this.f6578f);
        }
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 7) {
            return;
        }
        y.e.a(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
    }
}
