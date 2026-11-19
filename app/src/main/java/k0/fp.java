package k0;

import android.drm.DrmManagerClient;
import android.os.SystemProperties;
import android.provider.CalendarContract;
import android.text.format.DateFormat;
import android.text.format.Time;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class fp extends nt {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static int f5396s = 10;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static int f5397t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static int f5398u = 9;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static int f5399v = 9;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static int f5400w = 9;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static int f5401x = 9;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static int f5402y = 9;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static int f5403z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5405c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f5406d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{5, 2}, new int[]{6, 12}, new int[]{7, 18}, new int[]{8, 18}, new int[]{9, 26}, new int[]{10, 34}, new int[]{11, 35}, new int[]{12, 9}, new int[]{13, 29}, new int[]{16, 6}, new int[]{17, 7}, new int[]{18, 8}, new int[]{19, 31}, new int[]{20, 30}, new int[]{21, 24}, new int[]{22, 1}, new int[]{23, 54}, new int[]{24, 0}, new int[]{25, 13}, new int[]{27, 5}, new int[]{28, 11}, new int[]{29, 25}, new int[]{30, 16}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public o1.g0 f5407e = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f5408f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f5409g = 2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f5410h = 3;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f5411i = 4;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f5412j = 5;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f5413k = 6;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f5414l = 7;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f5415m = 8;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Runnable f5416n = new a();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f5417o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Runnable f5418p = new b();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Runnable f5419q = new c();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Runnable f5420r = new d();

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
            l0.b0.b(fp.this.f5419q);
            fp.this.f5417o = 5;
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            fp fpVar = fp.this;
            int i2 = fpVar.f5417o - 1;
            fpVar.f5417o = i2;
            if (i2 <= 0) {
                l0.b0.p0(fpVar.f5419q);
                fp.this.f5417o = 5;
                return;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            if (u0.b.f17301a0 == 1) {
                switch (pt.f9191a) {
                    case 5571013:
                    case 7078342:
                        z.k.s(227, 198, 2, 42, 0);
                        break;
                    case 5636549:
                        z.k.s(227, 198, 2, 42, 1);
                        break;
                    case 12714440:
                        z.k.s(227, 198, 2, 42, 2);
                        break;
                }
                fp fpVar2 = fp.this;
                fpVar2.b3(fpVar2.f5407e.b(1, 10), fp.this.f5407e.b(6, 9), fp.this.f5407e.b(7, 9), fp.this.f5407e.b(3, 9), fp.this.f5407e.b(4, 9), fp.this.f5407e.b(5, 9), fp.this.f5407e.b(2, 0), fp.this.f5407e.b(8, 0));
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            fp.a3();
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0033  */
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
        } else if (i4 == 4) {
            iArr[2] = 2;
            iArr[3] = o0.e.C;
        } else if (i4 != 5) {
            switch (i4) {
                case 7:
                    iArr[2] = 2;
                    iArr[3] = o0.e.C;
                    break;
                case 8:
                case 9:
                case 10:
                    iArr[2] = 8;
                    iArr[3] = u0.b.u3;
                    break;
                default:
                    iArr[2] = 12;
                    break;
            }
        } else {
            iArr[2] = 7;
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
        this.f5407e.a();
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 1;
        otVar.f8833j = 0;
        otVar.f8838o = 0;
        otVar.f8832i = 1;
        if (App.c().getResources().getConfiguration().orientation == 1) {
            this.f8513a.f8832i = 0;
        }
        u0.c.f17381m.a(this.f5418p, 1);
        w0.e.f17810a.a(this.f5420r, 1);
        w0.e.f17814e.a(this.f5420r, 1);
        u0.c.f17387s.a(this.f5420r, 1);
        u0.c.f17369a.a(this.f5420r, 1);
        st.A(this.f5416n);
        st.A(this.f5420r);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 == 2) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            this.f5405c = b3 & 255;
            int i4 = 0;
            while (true) {
                iArr = this.f5406d;
                if (i4 >= iArr.length) {
                    break;
                }
                int i5 = this.f5405c;
                if (i5 == iArr[i4][0]) {
                    if (i5 == 0) {
                        break;
                    }
                    this.f5404b = i4;
                    break;
                }
                i4++;
            }
            switch (this.f5405c) {
                case 17:
                    for (int i6 = 0; i6 < (b4 & 255); i6++) {
                        l0.b0.l0(7, 0);
                    }
                    l0.b0.l0(7, 1);
                    break;
                case 18:
                    for (int i7 = 0; i7 < (b4 & 255); i7++) {
                        l0.b0.l0(8, 0);
                    }
                    l0.b0.l0(8, 1);
                    break;
                case 19:
                    for (int i8 = 0; i8 < (b4 & 255); i8++) {
                        l0.b0.l0(31, 0);
                    }
                    l0.b0.l0(31, 1);
                    break;
                case 20:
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
                        int i11 = this.f5404b;
                        if (i11 < iArr.length && i11 != 255) {
                            l0.b0.l0(iArr[i11][1], 1);
                        }
                        this.f5404b = 255;
                    }
                    break;
            }
            return;
        }
        if (b2 == 3) {
            int i12 = bArr[i2 + 2] & 255;
            int i13 = bArr[i2 + 3] & 255;
            st.z0(10, (i12 >> 7) & 1);
            st.z0(11, (i12 >> 6) & 1);
            st.z0(12, (i12 >> 5) & 1);
            st.z0(13, (i12 >> 4) & 1);
            st.z0(26, (i12 >> 3) & 1);
            st.z0(62, (i12 >> 2) & 1);
            st.z0(65, (i12 >> 1) & 1);
            st.z0(16, i12 & 1);
            st.z0(18, (i13 >> 7) & 1);
            st.z0(19, (i13 >> 6) & 1);
            st.z0(20, (i13 >> 5) & 1);
            st.z0(21, i13 & 15);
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
            } else if (i15 == 127) {
                st.z0(27, -1);
            } else {
                st.z0(27, i15);
            }
            if (i17 == 0) {
                st.z0(28, -2);
            } else if (i17 == 255) {
                st.z0(28, -3);
            } else if (i17 == 127) {
                st.z0(28, -1);
            } else {
                st.z0(28, i17);
            }
            int i18 = i2 + 6;
            st.z0(44, (bArr[i18] >> 4) & 15);
            st.z0(53, (bArr[i18] >> 3) & 1);
            st.z0(15, (bArr[i18] >> 2) & 1);
            st.z0(66, (bArr[i18] >> 1) & 1);
            st.z0(37, (bArr[i18] >> 0) & 1);
            int i19 = i2 + 7;
            st.z0(31, (bArr[i19] >> 6) & 3);
            st.z0(29, (bArr[i19] >> 4) & 3);
            st.z0(32, (bArr[i19] >> 2) & 3);
            st.z0(30, (bArr[i19] >> 0) & 3);
            int i20 = i2 + 8;
            st.z0(42, (bArr[i20] >> 7) & 1);
            st.z0(78, (bArr[i20] >> 6) & 1);
            st.z0(43, (bArr[i20] >> 5) & 1);
            st.z0(39, (bArr[i20] >> 4) & 1);
            st.z0(67, (bArr[i20] >> 3) & 1);
            st.z0(48, (bArr[i20] >> 2) & 1);
            st.z0(46, (bArr[i20] >> 1) & 1);
            st.z0(47, (bArr[i20] >> 0) & 1);
            int i21 = bArr[i2 + 9] & 255;
            if (i21 == 0) {
                st.z0(40, -2);
            } else if (i21 == 255) {
                st.z0(40, -3);
            } else if (i21 == 127) {
                st.z0(40, -1);
            } else {
                st.z0(40, i21);
            }
            int i22 = bArr[i2 + 10] & 255;
            if (i22 == 0) {
                st.z0(41, -2);
            } else if (i22 == 255) {
                st.z0(41, -3);
            } else if (i22 == 127) {
                st.z0(41, -1);
            } else {
                st.z0(41, i22);
            }
            int i23 = i2 + 11;
            st.z0(22, (bArr[i23] >> 7) & 1);
            st.z0(23, (bArr[i23] >> 6) & 1);
            st.z0(24, (bArr[i23] >> 5) & 1);
            st.z0(54, (bArr[i23] >> 4) & 1);
            return;
        }
        if (b2 == 6) {
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                int i24 = i2 + 2;
                st.z0(1, (bArr[i24] >> 7) & 1);
                st.z0(2, (bArr[i24] >> 6) & 1);
            } else {
                int i25 = i2 + 2;
                st.z0(1, (bArr[i25] >> 6) & 1);
                st.z0(2, (bArr[i25] >> 7) & 1);
            }
            int i26 = i2 + 2;
            st.z0(3, (bArr[i26] >> 4) & 1);
            st.z0(4, (bArr[i26] >> 5) & 1);
            st.z0(5, (bArr[i26] >> 3) & 1);
            st.z0(0, (bArr[i26] >> 2) & 1);
            return;
        }
        if (b2 == 10) {
            st.j(bArr[i2 + 3], bArr[i2 + 4], (bArr[i2 + 2] & 1) != 1 ? 1 : 0, 480);
            return;
        }
        if (b2 == 53) {
            int i27 = bArr[i2 + 8] & 255;
            if (i27 != 0) {
                u0.d.B3(SystemProperties.getInt("persist.fyt.temperature", 0) == 1 ? (((i27 * 9) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR) | 268435456) & (-1) : (i27 * 5) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR);
            } else {
                u0.d.B3(0);
            }
            int i28 = i2 + 2;
            l0.c0.a((bArr[i28] >> 5) & 1, (bArr[i28] >> 4) & 1, 0);
            return;
        }
        if (b2 != 56) {
            if (b2 != 127) {
                return;
            }
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        int i29 = i2 + 2;
        st.z0(99, (bArr[i29] >> 7) & 1);
        st.z0(100, (bArr[i29] >> 5) & 3);
        st.z0(101, (bArr[i29] >> 4) & 1);
        st.z0(102, (bArr[i29] >> 3) & 1);
        st.z0(103, (bArr[i29] >> 2) & 1);
        st.z0(104, (bArr[i29] >> 0) & 3);
        int i30 = i2 + 3;
        st.z0(105, (bArr[i30] >> 6) & 3);
        st.z0(106, (bArr[i30] >> 5) & 1);
        st.z0(107, (bArr[i30] >> 4) & 1);
        st.z0(108, (bArr[i30] >> 3) & 1);
        st.z0(109, (bArr[i30] >> 2) & 1);
        st.z0(110, (bArr[i30] >> 1) & 1);
        st.z0(111, (bArr[i30] >> 0) & 1);
        int i31 = i2 + 4;
        st.z0(112, (bArr[i31] >> 7) & 1);
        st.z0(113, (bArr[i31] >> 6) & 1);
        st.z0(114, (bArr[i31] >> 5) & 1);
        st.z0(115, (bArr[i31] >> 4) & 1);
        st.z0(116, (bArr[i31] >> 3) & 1);
        st.z0(117, (bArr[i31] >> 2) & 1);
        st.z0(118, (bArr[i31] >> 1) & 1);
        st.z0(119, (bArr[i31] >> 0) & 1);
        int i32 = i2 + 5;
        st.z0(120, (bArr[i32] >> 6) & 3);
        st.z0(121, (bArr[i32] >> 4) & 3);
        st.z0(122, (bArr[i32] >> 3) & 1);
        st.z0(123, (bArr[i32] >> 2) & 1);
        st.z0(124, (bArr[i32] >> 1) & 1);
        st.z0(125, (bArr[i32] >> 0) & 1);
        st.z0(126, 255 & bArr[i2 + 6]);
        int i33 = i2 + 7;
        st.z0(127, (bArr[i33] >> 7) & 1);
        st.z0(128, (bArr[i33] >> 6) & 1);
        st.z0(129, (bArr[i33] >> 5) & 1);
        st.z0(130, (bArr[i33] >> 4) & 1);
        st.z0(131, (bArr[i33] >> 3) & 1);
        st.z0(132, (bArr[i33] >> 2) & 1);
        st.z0(133, (bArr[i33] >> 1) & 1);
        st.z0(134, (bArr[i33] >> 0) & 1);
        int i34 = i2 + 8;
        st.z0(135, (bArr[i34] >> 6) & 3);
        st.z0(136, (bArr[i34] >> 4) & 3);
        st.z0(137, (bArr[i34] >> 2) & 3);
        st.z0(138, (bArr[i34] >> 0) & 3);
        int i35 = i2 + 9;
        st.z0(139, (bArr[i35] >> 6) & 3);
        st.z0(140, (bArr[i35] >> 4) & 3);
        st.z0(141, (bArr[i35] >> 3) & 1);
        st.z0(142, (bArr[i35] >> 2) & 1);
        st.z0(143, (bArr[i35] >> 1) & 1);
        st.z0(144, (bArr[i35] >> 0) & 1);
        int i36 = i2 + 10;
        st.z0(145, (bArr[i36] >> 7) & 1);
        st.z0(146, (bArr[i36] >> 6) & 1);
        st.z0(147, (bArr[i36] >> 5) & 1);
        st.z0(148, (bArr[i36] >> 4) & 1);
        st.z0(149, (bArr[i36] >> 3) & 1);
        st.z0(150, (bArr[i36] >> 2) & 1);
        st.z0(151, (bArr[i36] >> 0) & 3);
        int i37 = i2 + 11;
        st.z0(152, (bArr[i37] >> 6) & 3);
        st.z0(153, (bArr[i37] >> 4) & 3);
        st.z0(154, (bArr[i37] >> 3) & 1);
        st.z0(155, (bArr[i37] >> 1) & 3);
    }

    @Override // k0.nt
    public void W2() {
        this.f5407e.j();
        u0.c.f17381m.d(this.f5418p);
        l0.b0.p0(this.f5419q);
        w0.e.f17810a.d(this.f5420r);
        w0.e.f17814e.d(this.f5420r);
        u0.c.f17387s.d(this.f5420r);
        u0.c.f17369a.d(this.f5420r);
        st.r0(this.f5416n);
        st.r0(this.f5420r);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 164) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            z.k.s(227, -58, 2, iArr[0], iArr[1]);
        } else if (i2 == 1) {
            z.k.s(227, -1, 1, iArr[0]);
        } else {
            if (i2 != 2) {
                return;
            }
            b3(iArr[0], iArr[1], iArr[2], iArr[3], iArr[4], iArr[5], iArr[6], iArr[7]);
        }
    }

    public final void b3(int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        f5396s = i2;
        f5397t = i8;
        f5401x = i4;
        f5402y = i3;
        f5398u = i5;
        f5399v = i6;
        f5400w = i7;
        f5403z = i9;
        z.k.s(227, 199, 7, i2, i3, i4, i5, i6, i7, ((i8 << 7) & 128) | (i9 & 15));
        st.z0(160, f5402y);
        int iB = this.f5407e.b(7, 9);
        int i10 = f5402y;
        if (iB != i10) {
            this.f5407e.g(7, i10);
        }
        st.z0(159, f5401x);
        int iB2 = this.f5407e.b(6, 9);
        int i11 = f5401x;
        if (iB2 != i11) {
            this.f5407e.g(6, i11);
        }
        st.z0(156, f5398u);
        int iB3 = this.f5407e.b(3, 9);
        int i12 = f5398u;
        if (iB3 != i12) {
            this.f5407e.g(3, i12);
        }
        st.z0(157, f5399v);
        int iB4 = this.f5407e.b(4, 9);
        int i13 = f5399v;
        if (iB4 != i13) {
            this.f5407e.g(4, i13);
        }
        st.z0(158, f5400w);
        int iB5 = this.f5407e.b(5, 9);
        int i14 = f5400w;
        if (iB5 != i14) {
            this.f5407e.g(5, i14);
        }
        st.z0(161, f5396s);
        int iB6 = this.f5407e.b(1, 10);
        int i15 = f5396s;
        if (iB6 != i15) {
            this.f5407e.g(1, i15);
        }
        st.z0(162, f5397t);
        int iB7 = this.f5407e.b(2, 0);
        int i16 = f5397t;
        if (iB7 != i16) {
            this.f5407e.g(2, i16);
        }
        st.z0(163, f5403z);
        int iB8 = this.f5407e.b(8, 0);
        int i17 = f5403z;
        if (iB8 != i17) {
            this.f5407e.g(8, i17);
        }
    }
}
