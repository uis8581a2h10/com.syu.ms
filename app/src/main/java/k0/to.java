package k0;

import android.drm.DrmManagerClient;
import android.os.SystemProperties;
import android.provider.CalendarContract;
import android.text.Spanned;
import android.text.format.DateFormat;
import android.text.format.Time;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class to extends nt {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static int f10711r = 10;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static int f10712s = 9;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static int f10713t = 9;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static int f10714u = 9;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static int f10715v = 9;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static int f10716w = 9;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static int f10717x;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10719c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f10720d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{6, 13}, new int[]{7, 2}, new int[]{8, 18}, new int[]{9, 26}, new int[]{10, 1}, new int[]{11, 12}, new int[]{12, 0}, new int[]{13, 38}, new int[]{14, 5}, new int[]{15, 34}, new int[]{16, 35}, new int[]{17, 32}, new int[]{18, 33}, new int[]{19, 29}, new int[]{20, 7}, new int[]{21, 8}, new int[]{22, 31}, new int[]{23, 30}, new int[]{24, 24}, new int[]{25, 54}, new int[]{26, 18}, new int[]{27, 6}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f10721e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f10722f = new b();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10723g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f10724h = new c();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f10725i = new d();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public o1.g0 f10726j = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f10727k = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f10728l = 3;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f10729m = 4;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f10730n = 5;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f10731o = 6;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f10732p = 7;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f10733q = 8;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            int i2 = !DateFormat.is24HourFormat(App.c()) ? 1 : 0;
            byte b2 = (byte) (time.year + DrmManagerClient.ERROR_UNKNOWN);
            byte b3 = (byte) (time.month + 1);
            byte b4 = (byte) time.monthDay;
            byte b5 = (byte) time.hour;
            byte b6 = (byte) time.minute;
            z.k.s(227, 198, 6, 0, i2, 0, 0, 0, 0);
            z.k.s(227, 198, 6, 1, b2, b3, b4, b5, b6);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            to.a3();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(to.this.f10725i);
            to.this.f10723g = 5;
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            to toVar = to.this;
            int i2 = toVar.f10723g - 1;
            toVar.f10723g = i2;
            if (i2 <= 0) {
                l0.b0.p0(toVar.f10725i);
                to.this.f10723g = 5;
                return;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            if (u0.b.f17301a0 == 1) {
                z.k.s(227, 144, 2, 53, 0);
                to toVar2 = to.this;
                toVar2.b3(toVar2.f10726j.b(1, 10), to.this.f10726j.b(6, 9), to.this.f10726j.b(7, 9), to.this.f10726j.b(3, 9), to.this.f10726j.b(4, 9), to.this.f10726j.b(5, 9), to.this.f10726j.b(8, 0));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0031  */
    /* JADX WARN: Code duplicated, block: B:16:0x0038  */
    public static void a3() {
        int[] iArr = new int[7];
        int i2 = 0;
        for (int i3 = 0; i3 < 7; i3++) {
            iArr[i3] = 0;
        }
        iArr[0] = 192;
        iArr[1] = 5;
        int i4 = u0.b.D;
        if (i4 == 1) {
            iArr[2] = 1;
            int i5 = w0.d.f17791h;
            if (i5 == 65536) {
                iArr[3] = 0;
            } else if (i5 == 65537) {
                iArr[3] = 1;
            } else if (i5 == 65538) {
                iArr[3] = 2;
            } else if (i5 == 0 || i5 == 1) {
                iArr[3] = 16;
            }
            if (i5 < 65536 || i5 > 65538) {
                int i6 = w0.d.f17792i;
                iArr[4] = (i6 >> 8) & 255;
                iArr[5] = i6 & 255;
            } else {
                int i7 = w0.d.f17792i;
                iArr[4] = (i7 >> 8) & 255;
                iArr[5] = i7 & 255;
            }
        } else if (i4 == 10) {
            iArr[2] = 8;
            iArr[3] = u0.b.u3;
        } else if (i4 == 4) {
            iArr[2] = 2;
            iArr[3] = o0.e.C;
        } else if (i4 == 5) {
            iArr[2] = 7;
        } else if (i4 == 7) {
            iArr[2] = 2;
            iArr[3] = o0.e.C;
        } else if (i4 != 8) {
            iArr[2] = 12;
        } else {
            iArr[2] = 8;
            iArr[3] = u0.b.u3;
        }
        int[] iArr2 = new int[8];
        iArr2[0] = 227;
        while (i2 < 7) {
            int i8 = i2 + 1;
            iArr2[i8] = iArr[i2];
            i2 = i8;
        }
        z.k.s(iArr2);
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        this.f10726j.a();
        u0.c.f17381m.a(this.f10724h, 1);
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 1;
        otVar.f8832i = 1;
        otVar.f8833j = 0;
        otVar.f8838o = 0;
        w0.e.f17810a.a(this.f10722f, 1);
        w0.e.f17814e.a(this.f10722f, 1);
        u0.c.f17387s.a(this.f10722f, 1);
        u0.c.f17369a.a(this.f10722f, 1);
        st.A(this.f10721e);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 == 32) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            this.f10719c = b3 & 255;
            int i4 = 0;
            while (true) {
                iArr = this.f10720d;
                if (i4 >= iArr.length) {
                    break;
                }
                int i5 = this.f10719c;
                if (i5 == iArr[i4][0]) {
                    if (i5 == 0) {
                        break;
                    }
                    this.f10718b = i4;
                    break;
                }
                i4++;
            }
            switch (this.f10719c) {
                case 20:
                    for (int i6 = 0; i6 < (b4 & 255); i6++) {
                        l0.b0.l0(7, 0);
                    }
                    l0.b0.l0(7, 1);
                    break;
                case 21:
                    for (int i7 = 0; i7 < (b4 & 255); i7++) {
                        l0.b0.l0(8, 0);
                    }
                    l0.b0.l0(8, 1);
                    break;
                case 22:
                    for (int i8 = 0; i8 < (b4 & 255); i8++) {
                        l0.b0.l0(31, 0);
                    }
                    l0.b0.l0(31, 1);
                    break;
                case 23:
                    for (int i9 = 0; i9 < (b4 & 255); i9++) {
                        l0.b0.l0(30, 0);
                    }
                    l0.b0.l0(30, 1);
                    break;
                default:
                    int i10 = b4 & 255;
                    if (i10 == 1) {
                        if (i4 < iArr.length) {
                            l0.b0.l0(iArr[i4][1], 0);
                        }
                    } else if (i10 == 0) {
                        int i11 = this.f10718b;
                        if (i11 < iArr.length && i11 != 255) {
                            l0.b0.l0(iArr[i11][1], 1);
                        }
                        this.f10718b = 255;
                    }
                    break;
            }
        }
        if (b2 == 39) {
            int i12 = i2 + 2;
            st.z0(10, (bArr[i12] >> 7) & 1);
            st.z0(11, (bArr[i12] >> 6) & 1);
            st.z0(12, (bArr[i12] >> 5) & 1);
            st.z0(36, (bArr[i12] >> 3) & 3);
            st.z0(62, (bArr[i12] >> 2) & 1);
            st.z0(65, (bArr[i12] >> 1) & 1);
            st.z0(16, (bArr[i12] >> 0) & 1);
            int i13 = i2 + 3;
            st.z0(18, (bArr[i13] >> 7) & 1);
            st.z0(19, (bArr[i13] >> 6) & 1);
            st.z0(20, (bArr[i13] >> 5) & 1);
            st.z0(49, (bArr[i13] >> 4) & 1);
            st.z0(22, (bArr[i13] >> 3) & 1);
            st.z0(23, (bArr[i13] >> 2) & 1);
            st.z0(24, (bArr[i13] >> 1) & 1);
            st.z0(50, (bArr[i13] >> 0) & 1);
            int i14 = i2 + 4;
            int i15 = bArr[i14] & 255;
            int i16 = i2 + 5;
            int i17 = bArr[i16] & 255;
            if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                i15 = bArr[i16] & 255;
                i17 = bArr[i14] & 255;
            }
            if (i15 == 0) {
                st.z0(27, -2);
            } else if (i15 == 255) {
                st.z0(27, -3);
            } else if (i15 < 30 || i15 > 64) {
                st.z0(27, -1);
            } else {
                st.z0(27, i15);
            }
            if (i17 == 0) {
                st.z0(28, -2);
            } else if (i17 == 255) {
                st.z0(28, -3);
            } else if (i17 < 30 || i17 > 64) {
                st.z0(28, -1);
            } else {
                st.z0(28, i17);
            }
            int i18 = i2 + 6;
            st.z0(66, (bArr[i18] >> 7) & 1);
            st.z0(37, (bArr[i18] >> 0) & 1);
            int i19 = i2 + 7;
            st.z0(29, (bArr[i19] >> 4) & 15);
            st.z0(30, (bArr[i19] >> 0) & 15);
            st.z0(21, bArr[i2 + 8] & 255);
            return;
        }
        if (b2 == 41) {
            st.i(bArr[i2 + 2] & 255, bArr[i2 + 3] & 255, true, 1024);
            return;
        }
        if (b2 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        switch (b2) {
            case 34:
                if (pt.a()) {
                    u0.d.R2(l0.c0.F0(bArr[i2 + 2] & 255));
                    u0.d.S2(l0.c0.F0(bArr[i2 + 3] & 255));
                    u0.d.T2(l0.c0.F0(bArr[i2 + 4] & 255));
                    u0.d.U2(l0.c0.F0(bArr[i2 + 5] & 255));
                }
                break;
            case 35:
                if (pt.a()) {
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
                    u0.d.D2(l0.c0.F0(bArr[i20] & 255));
                    u0.d.E2(l0.c0.F0(bArr[i22] & 255));
                    u0.d.F2(l0.c0.F0(bArr[i24] & 255));
                    u0.d.G2(l0.c0.F0(bArr[i26] & 255));
                }
                break;
            case 36:
                byte b5 = bArr[i2 + 2];
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(1, (b5 >> 7) & 1);
                    st.z0(2, (b5 >> 6) & 1);
                } else {
                    st.z0(1, (b5 >> 6) & 1);
                    st.z0(2, (b5 >> 7) & 1);
                }
                st.z0(4, (b5 >> 5) & 1);
                st.z0(3, (b5 >> 4) & 1);
                st.z0(5, (b5 >> 3) & 1);
                break;
            default:
                switch (b2) {
                    case 53:
                        st.z0(126, ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 5] & 255));
                        st.z0(127, ((bArr[i2 + 9] << 16) & Spanned.SPAN_PRIORITY) | (65280 & (bArr[i2 + 10] << 8)) | (bArr[i2 + 11] & 255));
                        int i28 = i2 + 12;
                        st.z0(128, (bArr[i28] >> 7) & 1);
                        st.z0(129, (bArr[i28] >> 6) & 1);
                        st.z0(130, (bArr[i28] >> 0) & 15);
                        st.z0(131, (bArr[i2 + 13] >> 0) & 15);
                        int i29 = bArr[i2 + 8] & 255;
                        u0.d.B3(((bArr[i28] >> 7) & 1) == 1 ? (268435456 | ((i29 * 18) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR)) & (-1) : (i29 * 10) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR);
                        break;
                    case 54:
                        st.z0(99, bArr[i2 + 2] & 255);
                        st.z0(98, bArr[i2 + 3] & 255);
                        st.z0(101, bArr[i2 + 4] & 255);
                        st.z0(100, bArr[i2 + 5] & 255);
                        st.z0(102, bArr[i2 + 6] & 255);
                        break;
                    case 55:
                        st.z0(103, bArr[i2 + 2] & 255);
                        break;
                    case 56:
                        int i30 = i2 + 2;
                        st.z0(104, (bArr[i30] >> 7) & 1);
                        st.z0(105, (bArr[i30] >> 6) & 1);
                        st.z0(106, (bArr[i30] >> 5) & 1);
                        st.z0(107, (bArr[i30] >> 4) & 1);
                        st.z0(108, (bArr[i30] >> 2) & 3);
                        st.z0(109, (bArr[i30] >> 0) & 3);
                        st.z0(110, (bArr[i2 + 3] >> 0) & 255);
                        int i31 = i2 + 4;
                        st.z0(111, (bArr[i31] >> 7) & 1);
                        st.z0(112, (bArr[i31] >> 6) & 1);
                        st.z0(113, (bArr[i31] >> 5) & 1);
                        st.z0(114, (bArr[i31] >> 4) & 1);
                        st.z0(115, (bArr[i31] >> 3) & 1);
                        st.z0(116, (bArr[i31] >> 2) & 1);
                        st.z0(117, (bArr[i31] >> 0) & 3);
                        int i32 = i2 + 5;
                        st.z0(118, (bArr[i32] >> 5) & 7);
                        st.z0(119, (bArr[i32] >> 3) & 3);
                        st.z0(120, (bArr[i32] >> 0) & 7);
                        int i33 = i2 + 6;
                        st.z0(121, (bArr[i33] >> 6) & 3);
                        st.z0(122, (bArr[i33] >> 4) & 3);
                        st.z0(123, (bArr[i33] >> 3) & 1);
                        st.z0(124, (bArr[i33] >> 2) & 1);
                        st.z0(125, bArr[i2 + 7] & 255);
                        int i34 = i2 + 8;
                        st.z0(132, (bArr[i34] >> 7) & 1);
                        st.z0(133, (bArr[i34] >> 6) & 1);
                        st.z0(134, (bArr[i34] >> 5) & 1);
                        st.z0(135, (bArr[i34] >> 4) & 1);
                        st.z0(136, (bArr[i34] >> 3) & 1);
                        st.z0(137, (bArr[i34] >> 2) & 1);
                        st.z0(138, (bArr[i34] >> 1) & 1);
                        st.z0(139, (bArr[i34] >> 0) & 1);
                        int i35 = i2 + 9;
                        st.z0(140, (bArr[i35] >> 7) & 1);
                        st.z0(141, (bArr[i35] >> 6) & 1);
                        st.z0(142, (bArr[i35] >> 5) & 1);
                        break;
                }
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        this.f10726j.j();
        u0.c.f17381m.d(this.f10724h);
        l0.b0.p0(this.f10725i);
        w0.e.f17810a.d(this.f10722f);
        w0.e.f17814e.d(this.f10722f);
        u0.c.f17387s.d(this.f10722f);
        u0.c.f17369a.d(this.f10722f);
        st.r0(this.f10721e);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 150) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            z.k.s(227, 144, 2, iArr[0], iArr[1]);
        } else if (i2 == 1) {
            z.k.s(227, 198, 2, iArr[0], iArr[1]);
        } else {
            if (i2 != 2) {
                return;
            }
            b3(iArr[0], iArr[1], iArr[2], iArr[3], iArr[4], iArr[5], iArr[6]);
        }
    }

    public final void b3(int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        f10711r = i2;
        f10715v = i4;
        f10716w = i3;
        f10712s = i5;
        f10713t = i6;
        f10714u = i7;
        f10717x = i8;
        z.k.s(227, 199, 7, i2, i3, i4, i5, i6, i7, i8 & 15);
        st.z0(147, f10716w);
        int iB = this.f10726j.b(7, 9);
        int i9 = f10716w;
        if (iB != i9) {
            this.f10726j.g(7, i9);
        }
        st.z0(146, f10715v);
        int iB2 = this.f10726j.b(6, 9);
        int i10 = f10715v;
        if (iB2 != i10) {
            this.f10726j.g(6, i10);
        }
        st.z0(143, f10712s);
        int iB3 = this.f10726j.b(3, 9);
        int i11 = f10712s;
        if (iB3 != i11) {
            this.f10726j.g(3, i11);
        }
        st.z0(144, f10713t);
        int iB4 = this.f10726j.b(4, 9);
        int i12 = f10713t;
        if (iB4 != i12) {
            this.f10726j.g(4, i12);
        }
        st.z0(145, f10714u);
        int iB5 = this.f10726j.b(5, 9);
        int i13 = f10714u;
        if (iB5 != i13) {
            this.f10726j.g(5, i13);
        }
        st.z0(148, f10711r);
        int iB6 = this.f10726j.b(1, 10);
        int i14 = f10711r;
        if (iB6 != i14) {
            this.f10726j.g(1, i14);
        }
        st.z0(149, f10717x);
        int iB7 = this.f10726j.b(8, 0);
        int i15 = f10717x;
        if (iB7 != i15) {
            this.f10726j.g(8, i15);
        }
    }
}
