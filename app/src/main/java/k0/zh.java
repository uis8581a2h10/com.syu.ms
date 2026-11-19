package k0;

import android.drm.DrmManagerClient;
import android.net.ProxyProperties;
import android.os.SystemProperties;
import android.text.Spanned;
import android.text.format.DateFormat;
import android.text.format.Time;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class zh extends nt {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static int f12878z = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12879b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12882e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f12885h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12880c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f12881d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 3}, new int[]{4, 4}, new int[]{5, 18}, new int[]{6, 26}, new int[]{7, 2}, new int[]{8, 13}, new int[]{9, 6}, new int[]{10, 12}, new int[]{11, 5}, new int[]{12, 34}, new int[]{13, 35}, new int[]{14, 32}, new int[]{15, 33}, new int[]{16, 5}, new int[]{17, 29}, new int[]{18, 1}};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12883f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[][] f12884g = {new int[]{1, 3}, new int[]{2, 4}, new int[]{3, 34}, new int[]{4, 35}, new int[]{5, 32}, new int[]{6, 33}, new int[]{7, 29}, new int[]{8, 5}, new int[]{9, 6}, new int[]{10, 25}, new int[]{11, 25}, new int[]{16, 34}, new int[]{17, 35}, new int[]{18, 32}, new int[]{19, 33}, new int[]{32, 31}, new int[]{33, 30}};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f12886i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[][] f12887j = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 3}, new int[]{4, 4}, new int[]{5, 18}, new int[]{7, 1}, new int[]{8, 24}, new int[]{9, 25}, new int[]{10, 12}, new int[]{11, -1}, new int[]{12, -1}, new int[]{13, 63}, new int[]{14, -1}, new int[]{15, 54}, new int[]{16, 34}, new int[]{17, 35}, new int[]{18, 32}, new int[]{19, 33}, new int[]{20, 29}, new int[]{21, 6}, new int[]{22, 5}};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f12888k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f12889l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Runnable f12890m = new a();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f12891n = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f12892o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Runnable f12893p = new b();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Runnable f12894q = new c();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Runnable f12895r = new d();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f12896s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f12897t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Runnable f12898u = new e();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Runnable f12899v = new f();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public o1.g0 f12900w = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f12901x = 15;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Runnable f12902y = new g();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            zh.this.a3();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            long millis = time.toMillis(false) / 6000;
            int i2 = !DateFormat.is24HourFormat(App.c()) ? 1 : 0;
            if (zh.this.f12891n == millis && zh.this.f12892o == i2) {
                return;
            }
            zh.this.f12891n = millis;
            zh.this.f12892o = i2;
            z.k.s(227, 197, 6, i2, (byte) (time.year + DrmManagerClient.ERROR_UNKNOWN), (byte) (time.month + 1), (byte) time.monthDay, (byte) time.hour, (byte) time.minute);
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            switch (pt.f9191a) {
                case 6095303:
                case 6160839:
                case 9830854:
                    z.k.s(227, 133, 1, 7);
                    break;
                case 6226375:
                case 10944966:
                    z.k.s(227, 133, 1, 9);
                    break;
                case 6291911:
                case 6488519:
                    z.k.s(227, 133, 1, 11);
                    break;
                case 6881734:
                    z.k.s(227, 133, 1, 5);
                    break;
                case 7733702:
                    z.k.s(227, 133, 1, 4);
                    break;
                case 9634246:
                case 9699782:
                    z.k.s(227, 133, 1, 6);
                    break;
                case 10682822:
                    z.k.s(227, 133, 1, 8);
                    break;
                case 11010502:
                    z.k.s(227, 133, 1, 10);
                    break;
                case 11534775:
                case 12190148:
                    z.k.s(227, 133, 1, 1);
                    break;
                case 12845508:
                    z.k.s(227, 133, 1, 2);
                    break;
                case 13500868:
                    z.k.s(227, 133, 1, 3);
                    break;
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            switch (pt.f9191a) {
                case 6095303:
                case 6160839:
                case 6226375:
                case 7733702:
                case 9634246:
                case 9699782:
                case 9830854:
                case 10682822:
                case 10944966:
                case 11010502:
                case 12190148:
                case 12845508:
                case 13500868:
                    zh.this.b3();
                    break;
                default:
                    l0.c0.E();
                    break;
            }
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(zh.this.f12899v);
            zh.this.f12897t = 5;
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            zh zhVar = zh.this;
            int i2 = zhVar.f12897t - 1;
            zhVar.f12897t = i2;
            if (i2 <= 0) {
                l0.b0.p0(zhVar.f12899v);
                zh.this.f12897t = 5;
                return;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            if (u0.b.f17301a0 == 1) {
                zh zhVar2 = zh.this;
                zhVar2.l3(zhVar2.f12900w.b(15, 1));
            }
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.f17342o == 1) {
                st.z0(160, 1);
            } else {
                st.z0(160, 0);
            }
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        u0.c.f17381m.a(this.f12898u, 1);
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 1;
        otVar.f8832i = 0;
        otVar.f8838o = 0;
        otVar.f8835l = 0;
        st.A(this.f12893p);
        switch (pt.f9191a) {
            case 4456887:
            case 7406022:
            case 7471558:
            case 7602630:
                st.A(this.f12895r);
                break;
            case 4522423:
            case 12059063:
                break;
            case 6095303:
            case 6160839:
            case 6226375:
            case 7733702:
            case 9634246:
            case 9699782:
            case 9830854:
            case 10682822:
            case 10944966:
            case 11010502:
            case 12190148:
            case 12845508:
            case 13500868:
                u0.c.f17369a.a(this.f12895r, 1);
                break;
            case 6291911:
                ot otVar2 = this.f8513a;
                otVar2.f8832i = 1;
                otVar2.f8835l = 1;
                st.A(this.f12895r);
                u0.c.f17369a.a(this.f12895r, 1);
                u0.c.f17383o.a(this.f12890m, 1);
                w0.e.f17810a.a(this.f12890m, 1);
                w0.e.f17814e.a(this.f12890m, 1);
                u0.c.f17374f.a(this.f12902y, 1);
                break;
            case 6488519:
                ot otVar3 = this.f8513a;
                otVar3.f8832i = 1;
                otVar3.f8831h = 2;
                otVar3.f8835l = 1;
                st.A(this.f12895r);
                u0.c.f17369a.a(this.f12895r, 1);
                u0.c.f17383o.a(this.f12890m, 1);
                w0.e.f17810a.a(this.f12890m, 1);
                w0.e.f17814e.a(this.f12890m, 1);
                u0.c.f17374f.a(this.f12902y, 1);
                break;
            case 6881734:
                st.A(this.f12895r);
                u0.c.f17383o.a(this.f12890m, 1);
                w0.e.f17810a.a(this.f12890m, 1);
                w0.e.f17814e.a(this.f12890m, 1);
                break;
            case 7274948:
                st.A(this.f12890m);
                break;
            case 8257988:
            case 11665847:
            case 11731383:
            case 13566404:
                st.A(this.f12890m);
                u0.c.f17383o.a(this.f12890m, 1);
                w0.e.f17810a.a(this.f12890m, 1);
                w0.e.f17814e.a(this.f12890m, 1);
                break;
            default:
                st.A(this.f12895r);
                break;
        }
        st.A(this.f12894q);
        this.f12900w.a();
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int[][] iArr2;
        int[][] iArr3;
        byte b2 = bArr[i2];
        if (b2 == 6) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            byte b5 = bArr[i2 + 4];
            byte b6 = bArr[i2 + 5];
            st.z0(42, (b3 >> 7) & 1);
            int i4 = pt.f9191a;
            if (i4 == 6291911 || i4 == 6488519) {
                st.z0(43, (b3 >> 5) & 1);
            } else {
                st.z0(43, (b3 >> 3) & 1);
            }
            st.z0(55, (b3 >> 4) & 1);
            st.z0(48, (b3 >> 2) & 1);
            st.z0(46, (b3 >> 1) & 1);
            st.z0(47, (b3 >> 0) & 1);
            st.z0(81, (b4 >> 4) & 1);
            st.z0(84, (b4 >> 7) & 1);
            st.z0(82, (b4 >> 6) & 1);
            st.z0(83, (b4 >> 5) & 1);
            st.z0(44, (b4 >> 0) & 15);
            int i5 = b5 & 255;
            if (i5 == 0) {
                st.z0(40, -2);
            } else if (i5 == 254) {
                st.z0(40, -3);
            } else {
                st.z0(40, b5);
            }
            int i6 = b6 & 255;
            if (i6 == 0) {
                st.z0(41, -2);
                return;
            } else {
                if (i6 == 254) {
                    st.z0(41, -3);
                    return;
                }
                st.z0(41, b6);
            }
        }
        if (b2 == 41) {
            int i7 = i2 + 2;
            if (bArr[i7] != 1) {
                if (bArr[i7] == 2) {
                    byte b7 = bArr[i2 + 3];
                    if (f12878z == 1) {
                        if (b7 < 0) {
                            for (int i8 = 0; i8 < 0 - b7; i8++) {
                                l0.b0.l0(8, 0);
                                l0.b0.l0(8, 1);
                            }
                            return;
                        }
                        if (b7 > 0) {
                            for (int i9 = 0; i9 < b7; i9++) {
                                l0.b0.l0(7, 0);
                                l0.b0.l0(7, 1);
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            byte b8 = bArr[i2 + 3];
            byte b9 = bArr[i2 + 4];
            this.f12886i = b8 & 255;
            int i10 = 0;
            while (true) {
                iArr = this.f12887j;
                if (i10 >= iArr.length) {
                    break;
                }
                int i11 = this.f12886i;
                if (i11 == iArr[i10][0]) {
                    if (i11 == 0) {
                        break;
                    }
                    this.f12885h = i10;
                    break;
                }
                i10++;
            }
            int i12 = this.f12886i;
            if (i12 == 1) {
                if (f12878z == 1 && (b9 & 255) == 1) {
                    l0.b0.l0(7, 0);
                    l0.b0.l0(7, 1);
                    return;
                }
                return;
            }
            if (i12 == 2) {
                if (f12878z == 1 && (b9 & 255) == 1) {
                    l0.b0.l0(8, 0);
                    l0.b0.l0(8, 1);
                    return;
                }
                return;
            }
            if (i12 == 10) {
                if (f12878z == 1 && (b9 & 255) == 1) {
                    l0.b0.l0(12, 0);
                    l0.b0.l0(12, 1);
                    return;
                }
                return;
            }
            if (i12 != 13) {
                if ((b9 & 255) != 0) {
                    if (i10 < iArr.length) {
                        l0.b0.l0(iArr[i10][1], 0);
                        return;
                    }
                    return;
                } else {
                    int i13 = this.f12885h;
                    if (i13 < iArr.length && i13 != 255) {
                        l0.b0.l0(iArr[i13][1], 1);
                    }
                    this.f12885h = 255;
                    return;
                }
            }
            if ((b9 & 255) == 1) {
                if (this.f8513a.f8835l == 1) {
                    if (o1.u.a0()) {
                        o1.u.k();
                        return;
                    } else {
                        o1.u.z();
                        return;
                    }
                }
                if (o1.u.V()) {
                    o1.u.k();
                    return;
                } else {
                    o1.u.j();
                    return;
                }
            }
            return;
        }
        if (b2 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 57) {
            switch (bArr[i2 + 2]) {
                case 1:
                    if (bArr[i2 + 3] == 1) {
                        st.z0(101, bArr[i2 + 4] & 255);
                    }
                    break;
                case 2:
                    int i14 = i2 + 3;
                    if (bArr[i14] == 1) {
                        st.z0(102, bArr[i2 + 4] & 255);
                    } else if (bArr[i14] == 2) {
                        st.z0(103, bArr[i2 + 4] & 255);
                    } else if (bArr[i14] == 3) {
                        st.z0(104, bArr[i2 + 4] & 255);
                    } else if (bArr[i14] == 4) {
                        st.z0(115, bArr[i2 + 4] & 255);
                    } else if (bArr[i14] == 5) {
                        st.z0(116, bArr[i2 + 4] & 255);
                    }
                    break;
                case 3:
                    int i15 = i2 + 3;
                    if (bArr[i15] == 1) {
                        st.z0(105, bArr[i2 + 4] & 255);
                    } else if (bArr[i15] == 2) {
                        st.z0(106, bArr[i2 + 4] & 255);
                    }
                    break;
                case 4:
                    int i16 = i2 + 3;
                    if (bArr[i16] == 1) {
                        st.z0(117, bArr[i2 + 4] & 255);
                    } else if (bArr[i16] == 2) {
                        st.z0(118, bArr[i2 + 4] & 255);
                    } else if (bArr[i16] == 3) {
                        st.z0(119, bArr[i2 + 4] & 255);
                    } else if (bArr[i16] == 4) {
                        st.z0(120, bArr[i2 + 4] & 255);
                    } else if (bArr[i16] == 5) {
                        st.z0(121, bArr[i2 + 4] & 255);
                    } else if (bArr[i16] == 6) {
                        st.z0(149, bArr[i2 + 4] & 255);
                    } else if (bArr[i16] == 7) {
                        st.z0(150, bArr[i2 + 4] & 255);
                    } else if (bArr[i16] == 8) {
                        st.z0(151, bArr[i2 + 4] & 255);
                    }
                    break;
                case 5:
                    int i17 = i2 + 3;
                    if (bArr[i17] == 1) {
                        st.z0(122, bArr[i2 + 4] & 255);
                    } else if (bArr[i17] == 2) {
                        st.z0(123, bArr[i2 + 4] & 255);
                    } else if (bArr[i17] == 3) {
                        st.z0(124, bArr[i2 + 4] & 255);
                    }
                    break;
                case 6:
                    int i18 = i2 + 3;
                    if (bArr[i18] == 1) {
                        st.z0(125, bArr[i2 + 4] & 255);
                    } else if (bArr[i18] == 2) {
                        st.z0(126, bArr[i2 + 4] & 255);
                    }
                    break;
                case 7:
                    if (bArr[i2 + 3] == 1) {
                        st.z0(127, bArr[i2 + 4] & 255);
                    }
                    break;
                case 8:
                    if (bArr[i2 + 3] == 1) {
                        st.z0(128, bArr[i2 + 4] & 255);
                    }
                    break;
                case 9:
                    int i19 = i2 + 3;
                    if (bArr[i19] == 1) {
                        st.z0(129, bArr[i2 + 4] & 255);
                    } else if (bArr[i19] == 2) {
                        st.z0(130, bArr[i2 + 4] & 255);
                    } else if (bArr[i19] == 3) {
                        st.z0(131, bArr[i2 + 4] & 255);
                    } else if (bArr[i19] == 4) {
                        st.z0(152, bArr[i2 + 4] & 255);
                    } else if (bArr[i19] == 5) {
                        st.z0(153, bArr[i2 + 4] & 255);
                    } else if (bArr[i19] == 6) {
                        st.z0(154, bArr[i2 + 4] & 255);
                    } else if (bArr[i19] == 7) {
                        st.z0(155, bArr[i2 + 4] & 255);
                    }
                    break;
                case 10:
                    int i20 = i2 + 3;
                    if (bArr[i20] == 1) {
                        st.z0(132, bArr[i2 + 4] & 255);
                    } else if (bArr[i20] == 2) {
                        st.z0(133, bArr[i2 + 4] & 255);
                    } else if (bArr[i20] == 3) {
                        st.z0(134, bArr[i2 + 4] & 255);
                    } else if (bArr[i20] == 4) {
                        st.z0(135, bArr[i2 + 4] & 255);
                    }
                    break;
                case 11:
                    int i21 = i2 + 3;
                    if (bArr[i21] == 1) {
                        st.z0(156, bArr[i2 + 4] & 255);
                    } else if (bArr[i21] == 2) {
                        st.z0(157, bArr[i2 + 4] & 255);
                    } else if (bArr[i21] == 3) {
                        st.z0(158, bArr[i2 + 4] & 255);
                    } else if (bArr[i21] == 4) {
                        st.z0(159, bArr[i2 + 4] & 255);
                    }
                    break;
                case 12:
                    if (bArr[i2 + 3] == 1) {
                        st.z0(161, bArr[i2 + 4] & 255);
                    }
                    break;
            }
        }
        if (b2 == 125) {
            int i22 = bArr[i2 + 2] & 255;
            if (i22 == 1) {
                if (SystemProperties.getInt("persist.fyt.leftrightlighttype", 0) == 0) {
                    int i23 = i2 + 3;
                    l0.c0.b((bArr[i23] >> 3) & 1, (bArr[i23] >> 4) & 1, 0);
                    return;
                } else {
                    int i24 = i2 + 3;
                    l0.c0.a((bArr[i24] >> 3) & 1, (bArr[i24] >> 4) & 1, 0);
                    return;
                }
            }
            if (i22 == 3) {
                int i25 = ((bArr[i2 + 3] & 255) | ((bArr[i2 + 4] << 8) & 65280)) / 100;
                st.z0(1031, i25);
                o1.x.C(pt.f9201f, 1049, new int[]{1, i25}, null, null);
                return;
            }
            if (i22 != 5) {
                if (i22 == 8) {
                    st.i(bArr[i2 + 3], bArr[i2 + 4], true, 540);
                    this.f12896s = true;
                    return;
                } else {
                    if (i22 != 10) {
                        return;
                    }
                    st.z0(1032, (bArr[i2 + 3] & 255) | ((bArr[i2 + 4] << 8) & 65280));
                    return;
                }
            }
            int i26 = bArr[i2 + 3] & 255;
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(2, (i26 >> 6) & 1);
                st.z0(1, (i26 >> 7) & 1);
            } else {
                st.z0(2, (i26 >> 7) & 1);
                st.z0(1, (i26 >> 6) & 1);
            }
            st.z0(4, (i26 >> 5) & 1);
            st.z0(3, (i26 >> 4) & 1);
            st.z0(5, (i26 >> 3) & 1);
            st.z0(0, (i26 >> 2) & 1);
            return;
        }
        if (b2 == 64) {
            byte b10 = bArr[i2 + 2];
            if (this.f12888k != b10) {
                this.f12888k = b10;
                int i27 = pt.f9191a;
                if (i27 == 6291911 || i27 == 6488519) {
                    if (b10 == 0) {
                        if (o1.u.a0()) {
                            return;
                        }
                        this.f12889l = true;
                        o1.u.z();
                        return;
                    }
                    if (b10 == 1 && this.f12889l && o1.u.a0()) {
                        l0.b0.l0(6, 0);
                        l0.b0.l0(6, 1);
                        return;
                    }
                    return;
                }
                if (b10 == 0) {
                    if (o1.u.V()) {
                        return;
                    }
                    this.f12889l = true;
                    o1.u.j();
                    return;
                }
                if (b10 == 1 && this.f12889l && o1.u.V()) {
                    l0.b0.l0(6, 0);
                    l0.b0.l0(6, 1);
                    return;
                }
                return;
            }
            return;
        }
        if (b2 == 65) {
            int i28 = i2 + 2;
            byte b11 = bArr[i28];
            int i29 = i2 + 3;
            byte b12 = bArr[i29];
            if (b11 == 1) {
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(2, (b12 >> 0) & 1);
                    st.z0(1, (b12 >> 1) & 1);
                } else {
                    st.z0(2, (b12 >> 1) & 1);
                    st.z0(1, (b12 >> 0) & 1);
                }
                st.z0(5, (b12 >> 4) & 1);
                st.z0(4, (b12 >> 3) & 1);
                st.z0(3, (b12 >> 2) & 1);
                return;
            }
            if (b11 == 2) {
                int i30 = ((bArr[i29] << 8) & 65280) | (bArr[i2 + 4] & 255);
                u0.d.A3((bArr[i29] & 128) != 0 ? 1000 - (65536 - i30) : i30 + 1000);
                st.z0(136, (bArr[i2 + 7] & 255) | ((bArr[i2 + 5] << 16) & Spanned.SPAN_PRIORITY) | ((bArr[i2 + 6] << 8) & 65280));
                return;
            }
            if (b11 == 3) {
                st.z0(110, ((bArr[i29] << 8) & 65280) | (bArr[i2 + 4] & 255));
                st.z0(111, ((bArr[i2 + 5] << 8) & 65280) | (bArr[i2 + 6] & 255));
                st.z0(112, ((bArr[i2 + 7] << 8) & 65280) | (bArr[i2 + 8] & 255));
                st.z0(113, ((bArr[i2 + 9] << 8) & 65280) | (bArr[i2 + 10] & 255));
                st.z0(114, ((bArr[i2 + 11] << 8) & 65280) | (bArr[i2 + 12] & 255));
                st.z0(147, bArr[i2 + 13] & 255);
                st.z0(148, bArr[i2 + 14] & 255);
                return;
            }
            if ((bArr[i28] & 255) == 128) {
                st.z0(107, bArr[i2 + 4] & 255);
                st.z0(108, bArr[i2 + 5] & 255);
                st.z0(109, bArr[i2 + 6] & 255);
                st.z0(138, bArr[i2 + 7] & 255);
                st.z0(139, bArr[i2 + 8] & 255);
                return;
            }
            if ((bArr[i28] & 255) == 133) {
                st.z0(137, bArr[i29] & 255);
                return;
            }
            if ((bArr[i28] & 255) == 168) {
                st.z0(140, (bArr[i29] >> 4) & 1);
                st.z0(141, (bArr[i29] >> 3) & 1);
                st.z0(142, (bArr[i29] >> 2) & 1);
                st.z0(143, (bArr[i29] >> 1) & 1);
                st.z0(144, (bArr[i29] >> 0) & 1);
                st.z0(145, bArr[i2 + 4] & 255);
                st.z0(146, bArr[i2 + 5] & 255);
                return;
            }
            return;
        }
        switch (b2) {
            case 32:
                byte b13 = bArr[i2 + 2];
                byte b14 = bArr[i2 + 3];
                this.f12880c = b13 & 255;
                int i31 = 0;
                while (true) {
                    iArr2 = this.f12881d;
                    if (i31 < iArr2.length) {
                        int i32 = this.f12880c;
                        if (i32 != iArr2[i31][0]) {
                            i31++;
                        } else if (i32 != 0) {
                            this.f12879b = i31;
                        }
                    }
                }
                int i33 = this.f12880c;
                if (i33 != 1) {
                    if (i33 != 2) {
                        if (i33 != 10) {
                            if ((b14 & 255) == 0) {
                                int i34 = this.f12879b;
                                if (i34 < iArr2.length && i34 != 255) {
                                    l0.b0.l0(iArr2[i34][1], 1);
                                }
                                this.f12879b = 255;
                            } else if (i31 < iArr2.length) {
                                l0.b0.l0(iArr2[i31][1], 0);
                            }
                            break;
                        } else if (f12878z == 1 && (b14 & 255) == 1) {
                            l0.b0.l0(12, 0);
                            l0.b0.l0(12, 1);
                            break;
                        }
                    } else if (f12878z == 1 && (b14 & 255) == 1) {
                        l0.b0.l0(8, 0);
                        l0.b0.l0(8, 1);
                        break;
                    }
                } else if (f12878z == 1 && (b14 & 255) == 1) {
                    l0.b0.l0(7, 0);
                    l0.b0.l0(7, 1);
                    break;
                }
                break;
            case 33:
                byte b15 = bArr[i2 + 2];
                byte b16 = bArr[i2 + 3];
                int i35 = i2 + 4;
                byte b17 = bArr[i35];
                int i36 = i2 + 5;
                byte b18 = bArr[i36];
                byte b19 = bArr[i2 + 6];
                st.z0(10, (b15 >> 7) & 1);
                st.z0(11, (b15 >> 6) & 1);
                st.z0(12, (b15 >> 5) & 1);
                st.z0(13, (b15 >> 4) & 1);
                st.z0(53, (b15 >> 3) & 1);
                st.z0(14, (b15 >> 2) & 1);
                st.z0(15, (b15 >> 1) & 1);
                st.z0(38, (b15 >> 0) & 1);
                int i37 = b16 >> 5;
                st.z0(77, i37 & 7);
                st.z0(18, (b16 >> 7) & 1);
                st.z0(19, (b16 >> 6) & 1);
                st.z0(20, i37 & 1);
                int i38 = i2 + 7;
                st.z0(49, (bArr[i38] >> 5) & 1);
                st.z0(21, (b16 >> 0) & 15);
                if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                    b17 = bArr[i36];
                    b18 = bArr[i35];
                }
                byte b20 = b18;
                int i39 = (bArr[i38] >> 3) & 1;
                int i40 = b17 & 255;
                if (i40 == 0) {
                    st.z0(27, -2);
                } else if (i40 == 254) {
                    st.z0(27, -3);
                } else {
                    st.z0(27, b17 + i39);
                }
                int i41 = b20 & 255;
                if (i41 == 0) {
                    st.z0(28, -2);
                } else if (i41 == 254) {
                    st.z0(28, -3);
                } else {
                    st.z0(28, b20 + i39);
                }
                st.z0(29, b19 & 3);
                st.z0(30, (b19 >> 2) & 3);
                st.z0(26, (bArr[i38] >> 7) & 1);
                st.z0(37, (bArr[i38] >> 6) & 1);
                st.z0(33, (bArr[i38] >> 4) & 1);
                st.z0(56, (bArr[i38] >> 3) & 1);
                st.z0(52, (bArr[i38] >> 2) & 1);
                st.z0(64, (bArr[i38] >> 0) & 3);
                int i42 = i2 + 8;
                st.z0(22, (bArr[i42] >> 7) & 1);
                st.z0(23, (bArr[i42] >> 6) & 1);
                st.z0(24, (bArr[i42] >> 5) & 1);
                st.z0(50, (bArr[i42] >> 4) & 1);
                st.z0(25, (bArr[i42] >> 0) & 15);
                break;
            case 34:
                byte b21 = bArr[i2 + 2];
                byte b22 = bArr[i2 + 3];
                byte b23 = bArr[i2 + 4];
                byte b24 = bArr[i2 + 5];
                u0.d.R2(c3(b21 & 255));
                u0.d.S2(c3(b22 & 255));
                u0.d.T2(c3(b23 & 255));
                u0.d.U2(c3(b24 & 255));
                break;
            case 35:
                byte b25 = bArr[i2 + 2];
                byte b26 = bArr[i2 + 3];
                byte b27 = bArr[i2 + 4];
                byte b28 = bArr[i2 + 5];
                if (b25 == 0 && b26 == 0 && b27 == 0 && b28 == 0) {
                    u0.d.C2(0);
                } else if ((l0.c0.f13057g != b25 || l0.c0.f13058h != b26 || l0.c0.f13059i != b27 || l0.c0.f13060j != b28) && u0.b.f17342o == 0) {
                    u0.d.C2(1);
                    l0.c0.f13061k = 4;
                    l0.b0.b(l0.c0.f13062l);
                }
                l0.c0.f13057g = b25;
                l0.c0.f13058h = b26;
                l0.c0.f13059i = b27;
                l0.c0.f13060j = b28;
                u0.d.D2(c3(b25 & 255));
                u0.d.E2(c3(b26 & 255));
                u0.d.F2(c3(b27 & 255));
                u0.d.G2(c3(b28 & 255));
                break;
            default:
                switch (b2) {
                    case 37:
                        byte b29 = bArr[i2 + 2];
                        st.z0(99, (b29 >> 1) & 1);
                        st.z0(100, (b29 >> 0) & 1);
                        break;
                    case 38:
                        if (!this.f12896s) {
                            st.l(bArr[i2 + 2], bArr[i2 + 3], false, 540);
                        }
                        break;
                    case 39:
                        byte b30 = bArr[i2 + 2];
                        byte b31 = bArr[i2 + 3];
                        int i43 = b30 & 255;
                        this.f12883f = i43;
                        int i44 = 0;
                        while (true) {
                            iArr3 = this.f12884g;
                            if (i44 < iArr3.length) {
                                int i45 = this.f12883f;
                                if (i45 != iArr3[i44][0]) {
                                    i44++;
                                } else if (i45 != 0) {
                                    this.f12882e = i44;
                                }
                            }
                        }
                        if (i43 == 32) {
                            for (int i46 = 0; i46 < (b31 & 255); i46++) {
                                l0.b0.l0(31, 0);
                            }
                            l0.b0.l0(31, 1);
                        } else if (i43 == 33) {
                            for (int i47 = 0; i47 < (b31 & 255); i47++) {
                                l0.b0.l0(30, 0);
                            }
                            l0.b0.l0(30, 1);
                        } else if ((b31 & 255) == 0) {
                            int i48 = this.f12882e;
                            if (i48 < iArr3.length && i48 != 255) {
                                l0.b0.l0(iArr3[i48][1], 1);
                            }
                            this.f12882e = 255;
                        } else if (i44 < iArr3.length) {
                            l0.b0.l0(iArr3[i44][1], 0);
                        }
                        break;
                }
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        this.f12900w.j();
        u0.c.f17381m.d(this.f12898u);
        l0.b0.p0(this.f12899v);
        u0.c.f17383o.d(this.f12890m);
        w0.e.f17810a.d(this.f12890m);
        w0.e.f17814e.d(this.f12890m);
        st.r0(this.f12890m);
        st.r0(this.f12895r);
        st.r0(this.f12894q);
        st.r0(this.f12893p);
        u0.c.f17369a.d(this.f12895r);
        u0.c.f17374f.d(this.f12902y);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 163) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 1003) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            if (u0.b.f17342o == 1) {
                z.k.s(227, 199, 3, 12, 1, 0);
                return;
            } else {
                z.k.s(227, 199, 3, 12, 1, 9);
            }
        }
        switch (i2) {
            case 0:
                z.k.s(227, 199, 3, iArr[0], iArr[1], iArr[2]);
                break;
            case 1:
                z.k.s(227, 131, 2, iArr[0], iArr[1]);
                break;
            case 2:
                z.k.s(227, 144, 2, iArr[0], iArr[1]);
                break;
            case 3:
                z.k.s(227, 168, 2, iArr[0], iArr[1]);
                break;
            case 4:
                z.k.s(227, 239, 3, 125, 75, iArr[0]);
                break;
            case 5:
                z.k.s(227, 200, 2, iArr[0], iArr[1]);
                break;
            case 6:
                z.k.s(227, 239, 11, 125, i.a.Theme_actionModeFindDrawable, iArr[0], iArr[1], iArr[2], iArr[3], iArr[4], 0, 0, 0, 0);
                break;
            case 7:
                l3(iArr[0]);
                break;
        }
    }

    public void a3() {
        int[] iArr = new int[37];
        boolean z2 = false;
        iArr[0] = 227;
        iArr[1] = 196;
        iArr[2] = 34;
        int i2 = u0.b.D;
        if (i2 != 1) {
            switch (i2) {
                case 8:
                case 9:
                case 10:
                    k3(u0.b.l3);
                    z2 = true;
                    break;
                default:
                    iArr[3] = 12;
                    break;
            }
        } else {
            int i3 = w0.d.f17791h;
            if (i3 == 65536) {
                iArr[3] = 1;
            } else if (i3 == 65537) {
                iArr[3] = 2;
            } else if (i3 == 65538) {
                iArr[3] = 3;
            } else if (i3 == 0) {
                iArr[3] = 4;
            } else if (i3 == 1) {
                iArr[3] = 5;
            }
            if (i3 < 65536 || i3 > 65538) {
                int i4 = w0.d.f17792i;
                iArr[4] = ((i4 / 1000) % 10) + 48;
                iArr[5] = ((i4 / 100) % 10) + 48;
                iArr[6] = ((i4 / 10) % 10) + 48;
                iArr[7] = (i4 % 10) + 48;
                iArr[8] = 75;
                iArr[9] = 104;
                iArr[10] = 122;
            } else {
                int i5 = w0.d.f17792i;
                if (i5 / 10000 == 0) {
                    iArr[4] = ((i5 / 1000) % 10) + 48;
                    iArr[5] = ((i5 / 100) % 10) + 48;
                    iArr[6] = 46;
                    iArr[7] = ((i5 / 10) % 10) + 48;
                    iArr[8] = (i5 % 10) + 48;
                    iArr[9] = 77;
                    iArr[10] = 104;
                    iArr[11] = 122;
                } else {
                    iArr[4] = (i5 / 10000) + 48;
                    iArr[5] = ((i5 / 1000) % 10) + 48;
                    iArr[6] = ((i5 / 100) % 10) + 48;
                    iArr[7] = 46;
                    iArr[8] = ((i5 / 10) % 10) + 48;
                    iArr[9] = (i5 % 10) + 48;
                    iArr[10] = 77;
                    iArr[11] = 104;
                    iArr[12] = 122;
                }
            }
        }
        if (z2) {
            return;
        }
        z.k.s(iArr);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0063  */
    /* JADX WARN: Code duplicated, block: B:21:0x0069  */
    public final void b3() {
        int[] iArr = new int[4];
        int i2 = 0;
        iArr[0] = 192;
        iArr[1] = 2;
        int i3 = u0.b.D;
        if (i3 == 10) {
            iArr[2] = 8;
            iArr[3] = 16;
        } else if (i3 != 13) {
            switch (i3) {
                case 1:
                    iArr[2] = 1;
                    iArr[3] = 1;
                    break;
                case 2:
                    iArr[2] = 5;
                    iArr[3] = 64;
                    break;
                case 3:
                    iArr[2] = 11;
                    iArr[3] = 16;
                    break;
                case 4:
                    int i4 = o0.e.H;
                    if (i4 == 1) {
                        iArr[2] = 2;
                        iArr[3] = 33;
                    } else if (i4 == 2) {
                        iArr[2] = 9;
                        iArr[3] = 33;
                    } else if (i4 == 3) {
                        iArr[2] = 8;
                        iArr[3] = 33;
                    }
                    break;
                case 5:
                    iArr[2] = 7;
                    iArr[3] = 48;
                    break;
                case 6:
                    iArr[2] = 3;
                    iArr[3] = 48;
                    break;
                case 7:
                    iArr[2] = 6;
                    iArr[3] = 18;
                    break;
                case 8:
                    iArr[2] = 8;
                    iArr[3] = 16;
                    break;
                default:
                    iArr[2] = 12;
                    iArr[3] = 48;
                    break;
            }
        } else {
            iArr[2] = 7;
            iArr[3] = 48;
        }
        int[] iArr2 = new int[5];
        iArr2[0] = 227;
        while (i2 < 4) {
            int i5 = i2 + 1;
            iArr2[i5] = iArr[i2];
            i2 = i5;
        }
        z.k.s(iArr2);
    }

    public int c3(int i2) {
        switch (i2) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 5;
            case 6:
                return 7;
            case 7:
                return 8;
            default:
                return 10;
        }
    }

    public void k3(String str) {
        if (str == null) {
            str = ProxyProperties.LOCAL_EXCL_LIST;
        }
        int[] iArr = new int[37];
        byte[] bytes = str.getBytes();
        iArr[0] = 227;
        iArr[1] = 196;
        iArr[2] = 34;
        iArr[3] = 9;
        int length = bytes.length <= 33 ? bytes.length : 33;
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2 + 4] = bytes[i2];
        }
        z.k.s(iArr);
    }

    public final void l3(int i2) {
        st.z0(162, i2);
        f12878z = i2;
        int iB = this.f12900w.b(15, 1);
        int i3 = f12878z;
        if (iB != i3) {
            this.f12900w.g(15, i3);
        }
    }
}
