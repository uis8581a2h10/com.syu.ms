package k0;

import android.drm.DrmManagerClient;
import android.os.SystemProperties;
import android.text.Spanned;
import android.text.format.DateFormat;
import android.text.format.Time;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class ks extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7361c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f7362d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{5, 18}, new int[]{6, 12}, new int[]{7, 2}, new int[]{8, 13}, new int[]{9, 18}, new int[]{10, 26}, new int[]{11, 13}, new int[]{12, 0}, new int[]{13, 5}, new int[]{14, 1}, new int[]{15, 1}, new int[]{16, 5}, new int[]{17, 54}, new int[]{18, 24}, new int[]{19, -1}, new int[]{20, 53}, new int[]{21, 58}, new int[]{22, 58}, new int[]{23, -1}, new int[]{24, 38}, new int[]{25, -1}, new int[]{26, 63}, new int[]{27, 25}, new int[]{28, 57}, new int[]{29, -1}, new int[]{30, -1}, new int[]{31, 62}, new int[]{32, 49}, new int[]{33, 40}, new int[]{34, 41}, new int[]{35, 42}, new int[]{36, 43}, new int[]{37, 44}, new int[]{38, 45}, new int[]{39, 46}, new int[]{40, 47}, new int[]{41, 48}, new int[]{49, 34}, new int[]{50, 35}, new int[]{51, 32}, new int[]{52, 33}, new int[]{53, 34}, new int[]{54, 33}, new int[]{55, 32}, new int[]{56, 35}, new int[]{57, 29}, new int[]{58, 6}, new int[]{64, 7}, new int[]{65, 8}, new int[]{66, 31}, new int[]{67, 30}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7363e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7364f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7365g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f7366h = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public byte f7367i = 5;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Runnable f7368j = new b();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Runnable f7369k = new c();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Runnable f7370l = new d();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Runnable f7371m = new e();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f7372n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Runnable f7373o = new f();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f7374p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Runnable f7375q = new g();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            z.k.s(227, -59, 6, (byte) (!DateFormat.is24HourFormat(App.c()) ? 1 : 0), (byte) (time.year + DrmManagerClient.ERROR_UNKNOWN), (byte) (time.month + 1), (byte) time.monthDay, (byte) time.hour, (byte) time.minute);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(ks.this.f7369k);
            ks.this.f7367i = (byte) 5;
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ks ksVar = ks.this;
            byte b2 = (byte) (ksVar.f7367i - 1);
            ksVar.f7367i = b2;
            if (b2 > 0) {
                z.k.s(227, 129, 1, u0.b.f17301a0);
            } else {
                l0.b0.p0(ksVar.f7369k);
                ks.this.f7367i = (byte) 5;
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.D != 13) {
                z.k.s(227, 198, 2, 1, 0);
            }
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.c0.B0();
            ks.this.f7372n = 4;
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ks ksVar = ks.this;
            int i2 = ksVar.f7372n;
            if (i2 > 0) {
                ksVar.f7372n = i2 - 1;
            }
            if (ksVar.f7372n == 0) {
                l0.c0.E();
            }
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ks.this.f7374p) {
                z.k.s(227, 144, 2, 65, 3);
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
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 1;
        otVar.f8832i = 0;
        otVar.f8835l = 1;
        otVar.f8825b = 0;
        otVar.f8826c = 0;
        otVar.f8827d = 0;
        otVar.f8838o = 0;
        otVar.f8831h = 0;
        otVar.f8840q = 0;
        st.A(this.f7373o);
        y0.g.f18089d.a(this.f7371m, 1);
        y0.g.f18090e.a(this.f7371m, 1);
        w0.e.f17810a.a(this.f7373o, 1);
        l0.b0.b(this.f7375q);
        u0.c.f17381m.a(this.f7368j, 1);
        st.A(this.f7366h);
        u0.c.f17369a.a(this.f7370l, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
        }
        switch (b2) {
            case 32:
                byte b3 = bArr[i2 + 2];
                byte b4 = bArr[i2 + 3];
                this.f7361c = b3 & 255;
                int i4 = 0;
                while (true) {
                    iArr = this.f7362d;
                    if (i4 < iArr.length) {
                        int i5 = this.f7361c;
                        if (i5 != iArr[i4][0]) {
                            i4++;
                        } else if (i5 != 0) {
                            this.f7360b = i4;
                        }
                    }
                }
                int i6 = this.f7361c;
                if (i6 != 31) {
                    switch (i6) {
                        case 64:
                            for (int i7 = 0; i7 < (b4 & 255); i7++) {
                                l0.b0.l0(7, 0);
                            }
                            l0.b0.l0(7, 1);
                            break;
                        case 65:
                            for (int i8 = 0; i8 < (b4 & 255); i8++) {
                                l0.b0.l0(8, 0);
                            }
                            l0.b0.l0(8, 1);
                            break;
                        case 66:
                            for (int i9 = 0; i9 < (b4 & 255); i9++) {
                                l0.b0.l0(31, 0);
                            }
                            l0.b0.l0(31, 1);
                            break;
                        case 67:
                            for (int i10 = 0; i10 < (b4 & 255); i10++) {
                                l0.b0.l0(30, 0);
                            }
                            l0.b0.l0(30, 1);
                            break;
                        default:
                            int i11 = b4 & 255;
                            if (i11 == 1) {
                                if (i4 < iArr.length) {
                                    l0.b0.l0(iArr[i4][1], 0);
                                }
                            } else if (i11 == 0) {
                                int i12 = this.f7360b;
                                if (i12 < iArr.length && i12 != 255) {
                                    l0.b0.l0(iArr[i12][1], 1);
                                }
                                this.f7360b = 255;
                            }
                            break;
                    }
                }
                break;
            case 33:
                int i13 = i2 + 2;
                st.z0(10, (bArr[i13] >> 7) & 1);
                st.z0(11, (bArr[i13] >> 6) & 1);
                st.z0(12, (bArr[i13] >> 5) & 1);
                st.z0(13, (bArr[i13] >> 4) & 1);
                st.z0(26, (bArr[i13] >> 3) & 1);
                st.z0(14, (bArr[i13] >> 2) & 1);
                st.z0(15, (bArr[i13] >> 1) & 1);
                st.z0(38, (bArr[i13] >> 0) & 1);
                int i14 = i2 + 3;
                st.z0(18, (bArr[i14] >> 7) & 1);
                st.z0(19, (bArr[i14] >> 6) & 1);
                st.z0(20, (bArr[i14] >> 5) & 1);
                st.z0(21, 15 & bArr[i14]);
                int i15 = i2 + 4;
                int i16 = bArr[i15] & 255;
                int i17 = i2 + 5;
                int i18 = bArr[i17] & 255;
                if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                    i16 = bArr[i17] & 255;
                    i18 = bArr[i15] & 255;
                }
                if (i16 == 0) {
                    st.z0(27, -2);
                } else if (i16 != 254) {
                    st.z0(27, i16);
                } else {
                    st.z0(27, -3);
                }
                if (i18 == 0) {
                    st.z0(28, -2);
                } else if (i18 != 254) {
                    st.z0(28, i18);
                } else {
                    st.z0(28, -3);
                }
                int i19 = i2 + 6;
                st.z0(54, (bArr[i19] >> 7) & 1);
                st.z0(29, (bArr[i19] >> 4) & 3);
                st.z0(30, (bArr[i19] >> 0) & 3);
                break;
            case 34:
                u0.d.R2(l0.c0.u1(bArr[i2 + 2] & 255));
                u0.d.S2(l0.c0.u1(bArr[i2 + 3] & 255));
                u0.d.T2(l0.c0.u1(bArr[i2 + 4] & 255));
                u0.d.U2(l0.c0.u1(bArr[i2 + 5] & 255));
                break;
            case 35:
                int i20 = i2 + 2;
                int i21 = bArr[i20] & 255;
                int i22 = i2 + 3;
                int i23 = bArr[i22] & 255;
                int i24 = i2 + 4;
                int i25 = bArr[i24] & 255;
                int i26 = i2 + 5;
                int i27 = bArr[i26] & 255;
                if (i21 == 0 && i23 == 0 && i25 == 0 && i27 == 0) {
                    u0.d.C2(0);
                } else if ((l0.c0.f13057g != i21 || l0.c0.f13058h != i23 || l0.c0.f13059i != i25 || l0.c0.f13060j != i27) && u0.b.f17342o == 0) {
                    u0.d.C2(1);
                    l0.c0.f13061k = 4;
                    l0.b0.b(l0.c0.f13062l);
                }
                l0.c0.f13057g = i21;
                l0.c0.f13058h = i23;
                l0.c0.f13059i = i25;
                l0.c0.f13060j = i27;
                u0.d.D2(l0.c0.u1(bArr[i20] & 255));
                u0.d.E2(l0.c0.u1(bArr[i22] & 255));
                u0.d.F2(l0.c0.u1(bArr[i24] & 255));
                u0.d.G2(l0.c0.u1(bArr[i26] & 255));
                break;
            case 36:
                int i28 = i2 + 2;
                l0.c0.a((bArr[i28] >> 7) & 1, (bArr[i28] >> 6) & 1, 0);
                break;
            case 37:
                if (pt.f9195c == 46) {
                    int i29 = i2 + 2;
                    if (this.f7364f != ((bArr[i29] >> 1) & 1)) {
                        int i30 = (bArr[i29] >> 1) & 1;
                        this.f7364f = i30;
                        if (i30 == 0) {
                            u0.d.R2(10);
                            u0.d.S2(10);
                            u0.d.T2(10);
                            u0.d.U2(10);
                            u0.d.D2(10);
                            u0.d.E2(10);
                            u0.d.F2(10);
                            u0.d.G2(10);
                        }
                        if (pt.f9195c == 57 && this.f8513a.f8835l == 1) {
                            if (this.f7364f == 1) {
                                if (!o1.u.a0()) {
                                    this.f7365g = true;
                                    o1.u.z();
                                }
                            } else if (o1.u.a0() && this.f7365g) {
                                l0.b0.l0(6, 0);
                                l0.b0.l0(6, 1);
                                this.f7365g = false;
                            }
                        }
                    }
                }
                int i31 = i2 + 2;
                st.z0(107, (bArr[i31] >> 1) & 1);
                st.z0(108, (bArr[i31] >> 0) & 1);
                break;
            case 38:
                st.k(bArr[i2 + 2], bArr[i2 + 3], false, 540);
                break;
            default:
                switch (b2) {
                    case 64:
                        int i32 = i2 + 2;
                        if (this.f7363e != bArr[i32]) {
                            byte b5 = bArr[i32];
                            this.f7363e = b5;
                            if (b5 == 1) {
                                if (!o1.u.S(a.b.Q)) {
                                    o1.u.z();
                                }
                            } else if (o1.u.S(a.b.Q)) {
                                l0.b0.l0(6, 0);
                                l0.b0.l0(6, 1);
                            }
                        }
                        break;
                    case 65:
                        byte b6 = bArr[i2 + 2];
                        if (b6 == 1) {
                            byte b7 = bArr[i2 + 3];
                            st.z0(101, (b7 >> 7) & 1);
                            st.z0(102, (b7 >> 6) & 1);
                            st.z0(103, (b7 >> 5) & 1);
                            st.z0(5, (b7 >> 4) & 1);
                            st.z0(4, (b7 >> 3) & 1);
                            st.z0(3, (b7 >> 2) & 1);
                            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                                st.z0(1, (b7 >> 1) & 1);
                                st.z0(2, (b7 >> 0) & 1);
                            } else {
                                st.z0(1, (b7 >> 0) & 1);
                                st.z0(2, (b7 >> 1) & 1);
                            }
                            break;
                        } else if (b6 == 2) {
                            int i33 = i2 + 3;
                            int i34 = i2 + 4;
                            st.z0(110, ((bArr[i33] << 8) & 65280) | ((bArr[i34] << 0) & 255));
                            st.z0(1032, ((bArr[i33] << 8) & 65280) | ((bArr[i34] << 0) & 255));
                            int i35 = i2 + 5;
                            int i36 = i2 + 6;
                            st.z0(109, ((bArr[i35] << 8) & 65280) | ((bArr[i36] << 0) & 255));
                            int i37 = (((bArr[i35] << 8) & 65280) | (bArr[i36] & 255)) / 100;
                            st.z0(1031, i37);
                            o1.x.C(pt.f9201f, 1049, new int[]{1, i37}, null, null);
                            st.z0(105, ((bArr[i2 + 7] << 8) & 65280) | ((bArr[i2 + 8] << 0) & 255));
                            int i38 = i2 + 9;
                            int i39 = i2 + 10;
                            st.z0(139, ((bArr[i38] << 8) & 65280) | ((bArr[i39] << 0) & 255));
                            st.z0(106, ((bArr[i2 + 11] << 16) & Spanned.SPAN_PRIORITY) | ((bArr[i2 + 12] << 8) & 65280) | ((bArr[i2 + 13] << 0) & 255));
                            st.z0(104, bArr[i2 + 14] & 255);
                            if (pt.a()) {
                                int i40 = (bArr[i39] & 255) | ((bArr[i38] << 8) & 65280);
                                u0.d.B3(SystemProperties.getInt("persist.fyt.temperature", 0) == 1 ? (((((32768 & i40) != 0 ? 1320 - (((65536 - i40) * 9) / 5) : ((i40 * 9) / 5) + 1320) / 10) * 10) | 268435456) & (-1) : (32768 & i40) != 0 ? 1000 - (65536 - i40) : i40 + 1000);
                            }
                            break;
                        } else if (b6 == 3) {
                            byte b8 = bArr[i2 + 3];
                            st.z0(99, (b8 >> 7) & 1);
                            st.z0(100, (b8 >> 6) & 1);
                            break;
                        }
                        break;
                    case 66:
                        st.z0(140, bArr[i2 + 6] & 255);
                        break;
                }
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        st.r0(this.f7373o);
        y0.g.f18089d.d(this.f7371m);
        y0.g.f18090e.d(this.f7371m);
        w0.e.f17810a.d(this.f7373o);
        u0.c.f17381m.d(this.f7368j);
        l0.b0.p0(this.f7369k);
        l0.b0.p0(this.f7375q);
        st.r0(this.f7366h);
        u0.c.f17369a.d(this.f7370l);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 141) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            z.k.s(227, 198, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 1) {
            z.k.s(227, 152, 9, iArr[0], iArr[1], iArr[2], iArr[3], iArr[4], 0, 0, 0, 0);
        } else if (i2 == 6 && pt.U == 1) {
            o1.x.x(pt.f9201f, 1001, iArr[0]);
        }
    }
}
