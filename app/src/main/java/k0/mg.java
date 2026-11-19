package k0;

import android.drm.DrmManagerClient;
import android.os.SystemProperties;
import android.text.format.DateFormat;
import android.text.format.Time;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class mg extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7987c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7988d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[][] f7989e = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 3}, new int[]{4, 4}, new int[]{5, 2}, new int[]{9, 18}, new int[]{10, 26}, new int[]{21, 6}, new int[]{22, -1}, new int[]{23, 1}};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7990f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f7991g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f7992h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f7993i = new a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f7994j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f7995k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Runnable f7996l = new b();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Runnable f7997m = new c();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Runnable f7998n = new d();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public byte f7999o = 5;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Runnable f8000p = new e();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Runnable f8001q = new f();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.f17301a0 == 1 && u0.b.f17315f == 1) {
                l0.c0.m();
            }
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Time f8003a;

        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            this.f8003a = time;
            time.setToNow();
            long millis = this.f8003a.toMillis(false) / 1000;
            int i2 = !DateFormat.is24HourFormat(App.c()) ? 1 : 0;
            if (mg.this.f7994j == millis && mg.this.f7995k == i2) {
                return;
            }
            mg.this.f7994j = millis;
            mg.this.f7995k = i2;
            Time time2 = this.f8003a;
            byte b2 = (byte) (time2.year + DrmManagerClient.ERROR_UNKNOWN);
            byte b3 = (byte) (time2.month + 1);
            byte b4 = (byte) time2.monthDay;
            byte b5 = (byte) time2.hour;
            byte b6 = (byte) time2.minute;
            byte b7 = (byte) time2.second;
            if (b5 >= 12) {
                z.k.s(227, -58, 7, 1, b5 & 127, b6, ((i2 << 6) & 64) | (b7 & 63) | 128, b2, b3, b4);
            } else {
                z.k.s(227, -58, 7, 1, b5 & 127, b6, (((i2 << 6) & 64) | (b7 & 63)) & 127, b2, b3, b4);
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            mg.this.j3(h0.c.f2498h);
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            mg.this.i3((byte) 112, u0.b.l3);
            mg.this.i3((byte) 113, u0.b.m3);
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.f17301a0 != 1) {
                z.k.s(227, 192, 8, 0, 0, 0, 0, 0, 0, 0, 0);
            } else {
                l0.b0.b(mg.this.f8001q);
                mg.this.f7999o = (byte) 5;
            }
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            mg mgVar = mg.this;
            byte b2 = (byte) (mgVar.f7999o - 1);
            mgVar.f7999o = b2;
            if (b2 > 0) {
                z.k.s(227, 129, 1, u0.b.f17301a0);
            } else {
                l0.b0.p0(mgVar.f8001q);
                mg.this.f7999o = (byte) 5;
            }
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        ot otVar = this.f8513a;
        otVar.f8840q = 1;
        if (pt.f9191a == 2556356) {
            otVar.f8824a = new String[]{"com.syu.canbus"};
            otVar.f8837n = 1;
            otVar.f8831h = 2;
        } else {
            if (App.c().getResources().getConfiguration().orientation == 1) {
                this.f8513a.f8824a = new String[]{"com.syu.canbus"};
            } else {
                this.f8513a.f8824a = null;
            }
            ot otVar2 = this.f8513a;
            otVar2.f8837n = 0;
            otVar2.f8831h = 0;
        }
        ot otVar3 = this.f8513a;
        otVar3.f8828e = 1;
        otVar3.f8829f = 1;
        otVar3.f8835l = 0;
        otVar3.f8830g = 1;
        otVar3.f8838o = 1;
        u0.c.f17381m.a(this.f8000p, 1);
        l0.b0.b(this.f7993i);
        u0.c.f17383o.a(this.f7998n, 1);
        u0.c.f17384p.a(this.f7998n, 1);
        st.A(this.f7996l);
        h0.d.f2525c.a(this.f7997m, 1);
        h0.d.f2523a.a(this.f7997m, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int i4;
        byte b2 = bArr[i2];
        if (b2 == 40) {
            st.z0(1032, ((bArr[i2 + 3] & 255) | ((bArr[i2 + 4] << 8) & 65280)) & 65535);
        }
        if (b2 == 41) {
            st.i(bArr[i2 + 2], bArr[i2 + 3], true, 540);
            return;
        }
        if (b2 == 48) {
            this.f7999o = (byte) 0;
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 80) {
            st.z0(99, ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 3] & 255));
            st.z0(98, ((bArr[i2 + 6] << 8) & 65280) | (bArr[i2 + 5] & 255));
            st.z0(101, ((bArr[i2 + 8] << 8) & 65280) | (bArr[i2 + 7] & 255));
            st.z0(100, (65280 & (bArr[i2 + 10] << 8)) | (bArr[i2 + 9] & 255));
            st.z0(102, bArr[i2 + 2] & 255);
            st.z0(103, bArr[i2 + 11] & 255);
            return;
        }
        if (b2 == 81) {
            this.f7990f = bArr[i2 + 2];
            return;
        }
        switch (b2) {
            case 32:
                byte b3 = bArr[i2 + 2];
                byte b4 = bArr[i2 + 3];
                this.f7987c = b3 & 255;
                int i5 = 0;
                while (true) {
                    int[][] iArr = this.f7989e;
                    if (i5 < iArr.length) {
                        int i6 = this.f7987c;
                        if (i6 != iArr[i5][0]) {
                            i5++;
                        } else if (i6 != 0) {
                            this.f7986b = i5;
                        }
                    }
                }
                int i7 = b4 & 255;
                if (this.f7988d != i7) {
                    this.f7988d = i7;
                    if (i7 == 1 && this.f7987c == 22) {
                        z.k.s(227, -58, 2, 2, 1);
                    }
                }
                if (i7 == 1) {
                    int[][] iArr2 = this.f7989e;
                    if (i5 < iArr2.length) {
                        l0.b0.l0(iArr2[i5][1], 0);
                    }
                } else if (i7 == 0) {
                    int i8 = this.f7986b;
                    int[][] iArr3 = this.f7989e;
                    if (i8 < iArr3.length) {
                        i4 = 255;
                        if (i8 != 255) {
                            l0.b0.l0(iArr3[i8][1], 1);
                        }
                    } else {
                        i4 = 255;
                    }
                    this.f7986b = i4;
                }
                break;
            case 33:
                byte b5 = bArr[i2 + 2];
                byte b6 = bArr[i2 + 3];
                int i9 = i2 + 4;
                byte b7 = bArr[i9];
                int i10 = i2 + 5;
                byte b8 = bArr[i10];
                byte b9 = bArr[i2 + 6];
                byte b10 = bArr[i2 + 7];
                st.z0(10, (b5 >> 7) & 1);
                st.z0(11, (b5 >> 6) & 1);
                st.z0(12, (b5 >> 5) & 1);
                st.z0(16, (b5 >> 4) & 1);
                st.z0(13, (b5 >> 3) & 1);
                st.z0(14, (b5 >> 2) & 1);
                st.z0(15, (b5 >> 1) & 1);
                st.z0(18, (b6 >> 7) & 1);
                st.z0(19, (b6 >> 6) & 1);
                int i11 = b6 >> 5;
                st.z0(20, i11 & 1);
                st.z0(77, i11 & 7);
                st.z0(21, 15 & b6);
                if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                    b7 = bArr[i10];
                    b8 = bArr[i9];
                }
                if (b7 == 0) {
                    st.z0(27, -2);
                } else if (b7 == 127) {
                    st.z0(27, -3);
                } else {
                    st.z0(27, b7);
                }
                if (b8 == 0) {
                    st.z0(28, -2);
                } else if (b8 == 127) {
                    st.z0(28, -3);
                } else {
                    st.z0(28, b8);
                }
                st.z0(37, (b9 >> 6) & 1);
                st.z0(65, (b9 >> 4) & 1);
                st.z0(53, (b9 >> 2) & 1);
                int i12 = b10 & 255;
                if (i12 != 255) {
                    u0.d.A3((i12 & 128) == 128 ? 1000 - ((256 - i12) * 10) : (i12 * 10) + 1000);
                } else {
                    u0.d.A3(0);
                }
                break;
            case 34:
                u0.d.R2(a3(bArr[i2 + 2] & 255));
                u0.d.S2(a3(bArr[i2 + 3] & 255));
                u0.d.T2(a3(bArr[i2 + 4] & 255));
                u0.d.U2(a3(bArr[i2 + 5] & 255));
                break;
            case 35:
                int i13 = i2 + 2;
                int i14 = bArr[i13] & 255;
                int i15 = i2 + 3;
                int i16 = bArr[i15] & 255;
                int i17 = i2 + 4;
                int i18 = bArr[i17] & 255;
                int i19 = i2 + 5;
                int i20 = bArr[i19] & 255;
                if (i14 == 0 && i16 == 0 && i18 == 0 && i20 == 0) {
                    u0.d.C2(0);
                } else if ((l0.c0.f13057g != i14 || l0.c0.f13058h != i16 || l0.c0.f13059i != i18 || l0.c0.f13060j != i20) && u0.b.f17342o == 0) {
                    u0.d.C2(1);
                    l0.c0.f13061k = 4;
                    l0.b0.b(l0.c0.f13062l);
                }
                l0.c0.f13057g = i14;
                l0.c0.f13058h = i16;
                l0.c0.f13059i = i18;
                l0.c0.f13060j = i20;
                u0.d.D2(a3(bArr[i13] & 255));
                u0.d.E2(a3(bArr[i15] & 255));
                u0.d.F2(a3(bArr[i17] & 255));
                u0.d.G2(a3(bArr[i19] & 255));
                break;
            case 36:
                int i21 = i2 + 2;
                byte b11 = bArr[i21];
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(1, (b11 >> 7) & 1);
                    st.z0(2, (b11 >> 6) & 1);
                } else {
                    st.z0(1, (b11 >> 6) & 1);
                    st.z0(2, (b11 >> 7) & 1);
                }
                st.z0(3, (b11 >> 4) & 1);
                st.z0(4, (b11 >> 5) & 1);
                st.z0(5, (b11 >> 3) & 1);
                st.z0(0, (b11 >> 2) & 1);
                if (st.l0() && !l0.c0.f13066p) {
                    int i22 = (bArr[i21] >> 1) & 1;
                    int i23 = (bArr[i21] >> 0) & 1;
                    boolean z2 = i22 == 0 && i23 == 1;
                    boolean z3 = i22 == 1 && i23 == 0;
                    int i24 = (i22 == 1 && i23 == 1) ? 1 : 0;
                    u0.i.l3().h4(4096, z2);
                    if (z2) {
                        l0.c0.f13070t = 1;
                    } else {
                        l0.c0.f13070t = 0;
                    }
                    u0.i.l3().h4(8192, z3);
                    if (z3) {
                        l0.c0.f13068r = 1;
                    } else {
                        l0.c0.f13068r = 0;
                    }
                    u0.d.I3(139, i24);
                    if (i24 == 0) {
                        l0.c0.f13072v = 0;
                    } else {
                        l0.c0.f13072v = 1;
                    }
                } else if (pt.f9191a == 2556356) {
                    int i25 = i2 + 3;
                    if (this.f7991g != ((bArr[i25] >> 0) & 1)) {
                        int i26 = (bArr[i25] >> 0) & 1;
                        this.f7991g = i26;
                        if (i26 != 1) {
                            st.a(0);
                        } else {
                            st.a(1);
                        }
                    }
                }
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f8000p);
        l0.b0.p0(this.f8001q);
        l0.b0.p0(this.f7993i);
        st.r0(this.f7996l);
        u0.c.f17383o.d(this.f7998n);
        u0.c.f17384p.d(this.f7998n);
        h0.d.f2525c.d(this.f7997m);
        h0.d.f2523a.d(this.f7997m);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 104) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            z.k.s(227, 232, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 1003) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            if (iArr[0] == 0) {
                z.k.s(227, -58, 2, 2, 1);
                return;
            } else {
                if (iArr[0] == 1) {
                    z.k.s(227, -58, 2, 2, 2);
                    return;
                }
                return;
            }
        }
        if (i2 == 1005) {
            int i3 = iArr[0] & 255;
            if (i3 == 254) {
                z.k.s(227, -58, 2, 2, 5);
                return;
            } else {
                if (i3 != 255) {
                    return;
                }
                z.k.s(227, -58, 2, 2, 6);
                return;
            }
        }
        if (i2 == 1029 && this.f7990f != 0) {
            int iW = (iArr[1] * 800) / 800;
            int i4 = (iArr[2] * 480) / 480;
            if (u0.b.f17342o == 1) {
                iW = (iArr[1] * 800) / a.f.w();
                i4 = (iArr[2] * 480) / a.f.i();
            }
            int i5 = iW & 255;
            int i6 = (iW >> 8) & 255;
            int i7 = i4 & 255;
            int i8 = 255 & (i4 >> 8);
            z.k.s(227, -48, 5, 1, i5, i6, i7, i8);
            z.k.s(227, -48, 5, 0, i5, i6, i7, i8);
        }
    }

    public final int a3(int i2) {
        if (i2 == 1) {
            return 9;
        }
        if (i2 == 2) {
            return 6;
        }
        if (i2 != 3) {
            return i2 != 4 ? 15 : 0;
        }
        return 3;
    }

    public final void i3(byte b2, String str) {
        if (str == null) {
            str = "Unkown";
        }
        int[] iArr = new int[24];
        for (int i2 = 0; i2 < 24; i2++) {
            iArr[i2] = 0;
        }
        iArr[0] = 227;
        iArr[1] = b2;
        iArr[2] = 21;
        iArr[3] = 17;
        int length = str.length() <= 10 ? str.length() : 10;
        for (int i3 = 0; i3 < length; i3++) {
            int iCodePointAt = str.codePointAt(i3);
            int i4 = i3 << 1;
            iArr[i4 + 4] = (iCodePointAt >> 8) & 255;
            iArr[i4 + 5] = iCodePointAt & 255;
        }
        z.k.s(iArr);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0014  */
    public final void j3(String str) {
        int i2;
        int i3 = h0.c.E;
        if (i3 == 2) {
            i2 = 2;
        } else if (i3 == 3) {
            i2 = 3;
        } else if (i3 == 4) {
            i2 = 1;
        } else if (i3 != 5) {
            i2 = 0;
        } else {
            i2 = 3;
        }
        if (str == null) {
            z.k.s(227, 197, 2, i2, 1);
            return;
        }
        byte[] bArr = new byte[22];
        byte[] bytes = str.getBytes();
        int length = bytes.length > 22 ? 22 : bytes.length;
        for (int i4 = 0; i4 < length; i4++) {
            bArr[i4] = bytes[i4];
        }
        for (int i5 = length; i5 < 22; i5++) {
            bArr[i5] = 0;
        }
        int[] iArr = new int[27];
        iArr[0] = -29;
        iArr[1] = -59;
        iArr[2] = 24;
        iArr[3] = i2;
        iArr[4] = 1;
        for (int i6 = 0; i6 < length; i6++) {
            iArr[i6 + 5] = bArr[i6];
        }
        z.k.s(iArr);
    }
}
