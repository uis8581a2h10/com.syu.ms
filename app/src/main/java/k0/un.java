package k0;

import android.net.ProxyProperties;
import android.net.wifi.BatchedScanSettings;
import android.os.SystemProperties;
import android.text.Spanned;
import android.text.format.DateFormat;
import android.text.format.Time;
import app.App;
import java.util.Calendar;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes2.dex */
public class un extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11117b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11120e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11118c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f11119d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 3}, new int[]{4, 4}, new int[]{7, 2}, new int[]{9, 18}, new int[]{10, 26}, new int[]{11, 13}, new int[]{21, 6}, new int[]{22, 29}, new int[]{135, 0}, new int[]{96, 34}, new int[]{97, 34}, new int[]{98, 33}, new int[]{99, 35}, new int[]{100, 35}, new int[]{101, 35}, new int[]{102, 32}, new int[]{103, 34}, new int[]{112, 29}, new int[]{113, 6}, new int[]{114, 1}, new int[]{115, 5}, new int[]{116, 30}, new int[]{117, 31}, new int[]{118, 16}, new int[]{119, 65}, new int[]{122, 40}, new int[]{123, 41}, new int[]{124, 42}, new int[]{125, 43}, new int[]{126, 44}, new int[]{127, 45}, new int[]{128, 24}, new int[]{129, 54}, new int[]{130, 21}, new int[]{131, 39}, new int[]{132, 78}, new int[]{133, -1}, new int[]{136, -1}, new int[]{137, 54}};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11121f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[][] f11122g = {new int[]{1, 75}, new int[]{2, 74}, new int[]{3, 74}, new int[]{4, 22}, new int[]{5, 54}, new int[]{6, 54}, new int[]{7, 76}, new int[]{8, 53}, new int[]{9, 74}, new int[]{10, 54}, new int[]{11, 21}, new int[]{12, 21}, new int[]{13, 21}, new int[]{14, 52}, new int[]{15, -1}, new int[]{16, 5}, new int[]{17, 18}, new int[]{18, 26}};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f11123h = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f11124i = new b();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f11125j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Runnable f11126k = new c();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Runnable f11127l = new d();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Runnable f11128m = new e();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f11129n = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f11130o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f11131p = ProxyProperties.LOCAL_EXCL_LIST;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f11132q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Runnable f11133r = new f();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Runnable f11134s = new g();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.f17342o == 1 || o1.u.S("com.syu.fourcamera2") || SystemProperties.getInt("persist.lsec.fourcamera2.show", 0) != 0) {
                z.k.s(227, 144, 1, 41);
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            z.k.s(227, -58, 4, 1, (byte) time.hour, (byte) time.minute, (byte) ((((byte) (Calendar.getInstance(TimeZone.getDefault()).get(9) == 0 ? 0 : 1)) << 7) | ((!DateFormat.is24HourFormat(App.c()) ? 1 : 0) << 6)));
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(un.this.f11127l);
            un.this.f11125j = 5;
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            un unVar = un.this;
            int i2 = unVar.f11125j - 1;
            unVar.f11125j = i2;
            if (i2 <= 0) {
                l0.b0.p0(unVar.f11127l);
                un.this.f11125j = 5;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            switch (pt.f9191a) {
                case 65989:
                    z.k.s(227, 226, 1, 18);
                    break;
                case 131525:
                    z.k.s(227, 226, 1, 19);
                    break;
                case 1704391:
                    z.k.s(227, 226, 1, 128);
                    break;
                case 1769927:
                    z.k.s(227, 226, 1, 129);
                    break;
                case 1835463:
                    z.k.s(227, 226, 1, 130);
                    break;
                case 1900999:
                    z.k.s(227, 226, 1, 1);
                    break;
                case 1966535:
                    z.k.s(227, 226, 1, 2);
                    break;
                case 2032071:
                    z.k.s(227, 226, 1, 3);
                    break;
                case 2097607:
                    z.k.s(227, 226, 1, 4);
                    break;
                case 4260295:
                    z.k.s(227, 226, 1, 20);
                    break;
                case 7668164:
                    z.k.s(227, 226, 1, 11);
                    break;
                case 7733700:
                    z.k.s(227, 226, 1, 10);
                    break;
                case 10224071:
                    z.k.s(227, 226, 1, 21);
                    break;
                case 13763014:
                    z.k.s(227, 226, 1, 12);
                    break;
                case 13828550:
                    z.k.s(227, 226, 1, 13);
                    break;
            }
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2;
            boolean z2;
            int i3 = h0.c.E;
            boolean z3 = true;
            boolean z4 = i3 == 5 || i3 == 3 || i3 == 4;
            switch (i3) {
                case 0:
                default:
                    i2 = 0;
                    break;
                case 1:
                case 2:
                case 6:
                    i2 = 2;
                    break;
                case 3:
                case 4:
                case 5:
                    i2 = 1;
                    break;
            }
            if (un.this.f11129n != i2) {
                un.this.f11129n = i2;
                z2 = true;
            } else {
                z2 = false;
            }
            if (un.this.f11131p.equals(h0.c.f2498h)) {
                z3 = z2;
            } else {
                un.this.f11131p = h0.c.f2498h;
                if (un.this.f11131p == null) {
                    un.this.f11131p = ProxyProperties.LOCAL_EXCL_LIST;
                    z3 = z2;
                }
            }
            if (z3) {
                un unVar = un.this;
                unVar.m3(unVar.f11129n, un.this.f11131p);
                if (un.this.f11130o != z4) {
                    un.this.f11130o = z4;
                    un.this.f11129n = 0;
                }
            }
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            un unVar = un.this;
            int i2 = unVar.f11132q;
            if (i2 > 0) {
                unVar.f11132q = i2 - 1;
            }
            if (unVar.f11132q == 0) {
                unVar.a3();
            }
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            un unVar = un.this;
            unVar.f11132q = 4;
            unVar.c3();
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        ot otVar = this.f8513a;
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8835l = 0;
        otVar.f8830g = 1;
        otVar.f8838o = 0;
        otVar.f8831h = 0;
        switch (pt.f9191a) {
            case 1704391:
                otVar.f8824a = new String[]{"com.syu.canbus"};
                otVar.f8832i = 1;
                h0.d.f2525c.a(this.f11128m, 1);
                h0.d.f2523a.a(this.f11128m, 1);
                st.A(this.f11133r);
                y0.g.f18089d.a(this.f11134s, 1);
                y0.g.f18090e.a(this.f11134s, 1);
                w0.e.f17810a.a(this.f11133r, 1);
                w0.e.f17814e.a(this.f11133r, 1);
                break;
            case 1769927:
            case 1835463:
            case 1900999:
            case 1966535:
            case 2032071:
            case 2097607:
            case 4260295:
            case 10224071:
            case 13763014:
                otVar.f8824a = new String[]{"com.syu.canbus"};
                otVar.f8832i = 1;
                break;
            case 13828550:
                otVar.f8824a = new String[]{"com.syu.canbus"};
                otVar.f8832i = 1;
                otVar.f8831h = 2;
                break;
            default:
                h0.d.f2525c.a(this.f11128m, 1);
                h0.d.f2523a.a(this.f11128m, 1);
                st.A(this.f11133r);
                y0.g.f18089d.a(this.f11134s, 1);
                y0.g.f18090e.a(this.f11134s, 1);
                w0.e.f17810a.a(this.f11133r, 1);
                w0.e.f17814e.a(this.f11133r, 1);
                ot otVar2 = this.f8513a;
                otVar2.f8824a = null;
                otVar2.f8832i = 0;
                break;
        }
        if (App.c().getResources().getConfiguration().orientation == 1) {
            ot otVar3 = this.f8513a;
            otVar3.f8824a = new String[]{"com.syu.canbus"};
            otVar3.f8832i = 0;
        }
        u0.c.f17381m.a(this.f11126k, 1);
        st.A(this.f11124i);
        st.z(this.f11123h);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4;
        int[][] iArr2;
        byte b2 = bArr[i2];
        if (b2 == -109) {
            st.z0(100, bArr[i2 + 2] & 255);
            st.z0(101, bArr[i2 + 3] & 255);
            st.z0(102, bArr[i2 + 4] & 255);
            st.z0(103, bArr[i2 + 5] & 255);
            st.z0(104, bArr[i2 + 6] & 255);
            st.z0(105, bArr[i2 + 7] & 255);
            st.z0(106, bArr[i2 + 8] & 255);
            st.z0(107, bArr[i2 + 9] & 255);
            st.z0(108, bArr[i2 + 10] & 255);
        }
        if (b2 == 41) {
            int i5 = pt.f9191a;
            if (i5 == 4260295 || i5 == 10224071 || i5 == 13763014) {
                st.i(bArr[i2 + 2] & 255, bArr[i2 + 3] & 255, true, 6303);
                return;
            } else {
                st.i(bArr[i2 + 2] & 255, bArr[i2 + 3] & 255, true, 5696);
                return;
            }
        }
        if (b2 == 50) {
            if (((bArr[i2 + 2] >> 3) & 1) == 1) {
                st.a(1);
                return;
            } else {
                st.a(0);
                return;
            }
        }
        if (b2 == 105) {
            int i6 = i2 + 2;
            st.z0(98, (bArr[i6] >> 2) & 1);
            st.z0(99, (bArr[i6] >> 3) & 1);
            return;
        }
        if (b2 == 47) {
            if (pt.a()) {
                this.f11121f = bArr[i2 + 2] & 255;
                int i7 = 0;
                while (true) {
                    iArr = this.f11122g;
                    if (i7 >= iArr.length) {
                        break;
                    }
                    int i8 = this.f11121f;
                    if (i8 == iArr[i7][0]) {
                        if (i8 == 0) {
                            break;
                        }
                        this.f11120e = i7;
                        break;
                    }
                    i7++;
                }
                if (this.f11121f == 0 || (i4 = this.f11120e) >= iArr.length) {
                    return;
                }
                l0.b0.l0(iArr[i4][1], 0);
                l0.b0.l0(this.f11122g[this.f11120e][1], 1);
                return;
            }
            return;
        }
        if (b2 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        switch (b2) {
            case 32:
                byte b3 = bArr[i2 + 2];
                byte b4 = bArr[i2 + 3];
                this.f11118c = b3 & 255;
                int i9 = 0;
                while (true) {
                    iArr2 = this.f11119d;
                    if (i9 < iArr2.length) {
                        int i10 = this.f11118c;
                        if (i10 != iArr2[i9][0]) {
                            i9++;
                        } else if (i10 != 0) {
                            this.f11117b = i9;
                        }
                    }
                }
                if (this.f11118c != 136) {
                    int i11 = b4 & 255;
                    if (i11 != 1) {
                        if (i11 == 0) {
                            int i12 = this.f11117b;
                            if (i12 < iArr2.length && i12 != 255) {
                                l0.b0.l0(iArr2[i12][1], 1);
                            }
                            this.f11117b = 255;
                        }
                    } else if (i9 < iArr2.length) {
                        l0.b0.l0(iArr2[i9][1], 0);
                    }
                } else if ((b4 & 255) == 1) {
                    if (u0.b.f17342o != 0) {
                        st.a(0);
                    } else {
                        st.a(1);
                    }
                }
                break;
            case 33:
                int i13 = i2 + 2;
                st.z0(10, (bArr[i13] >> 7) & 1);
                st.z0(11, (bArr[i13] >> 6) & 1);
                st.z0(12, (bArr[i13] >> 5) & 1);
                st.z0(16, (bArr[i13] >> 4) & 1);
                st.z0(13, (bArr[i13] >> 3) & 1);
                st.z0(14, (bArr[i13] >> 2) & 1);
                st.z0(65, (bArr[i13] >> 1) & 1);
                int i14 = i2 + 3;
                st.z0(18, (bArr[i14] >> 7) & 1);
                st.z0(19, (bArr[i14] >> 6) & 1);
                st.z0(20, (bArr[i14] >> 5) & 1);
                st.z0(21, (bArr[i14] >> 0) & 15);
                int i15 = i2 + 4;
                int i16 = bArr[i15] & 255;
                int i17 = i2 + 5;
                int i18 = bArr[i17] & 255;
                if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                    i18 = bArr[i15] & 255;
                    i16 = bArr[i17] & 255;
                }
                if (i16 == 0) {
                    st.z0(27, -2);
                } else if (i16 == 127) {
                    st.z0(27, -3);
                } else {
                    st.z0(27, i16);
                }
                if (i18 == 0) {
                    st.z0(28, -2);
                } else if (i18 == 127) {
                    st.z0(28, -3);
                } else {
                    st.z0(28, i18);
                }
                int i19 = i2 + 6;
                st.z0(38, (bArr[i19] >> 0) & 1);
                st.z0(33, (bArr[i19] >> 1) & 1);
                st.z0(53, (bArr[i19] >> 2) & 1);
                st.z0(17, (bArr[i19] >> 4) & 1);
                st.z0(37, (bArr[i19] >> 6) & 1);
                int i20 = i2 + 8;
                if ((bArr[i20] & 255) == 0) {
                    st.z0(40, -2);
                } else if ((bArr[i20] & 255) == 127) {
                    st.z0(40, -3);
                } else {
                    st.z0(40, bArr[i20] & 255);
                }
                int i21 = i2 + 9;
                st.z0(86, (bArr[i21] >> 0) & 1);
                st.z0(67, (bArr[i21] >> 1) & 1);
                st.z0(44, (bArr[i21] >> 4) & 15);
                u0.d.A3((bArr[i2 + 7] * 10) + 1000);
                break;
            case 34:
                u0.d.R2(l0.c0.K0(bArr[i2 + 2] & 255));
                u0.d.S2(l0.c0.K0(bArr[i2 + 3] & 255));
                u0.d.T2(l0.c0.K0(bArr[i2 + 4] & 255));
                u0.d.U2(l0.c0.K0(bArr[i2 + 5] & 255));
                break;
            case 35:
                int i22 = i2 + 2;
                int i23 = bArr[i22] & 255;
                int i24 = i2 + 3;
                int i25 = bArr[i24] & 255;
                int i26 = i2 + 4;
                int i27 = bArr[i26] & 255;
                int i28 = i2 + 5;
                int i29 = bArr[i28] & 255;
                if (i23 == 0 && i25 == 0 && i27 == 0 && i29 == 0) {
                    u0.d.C2(0);
                } else if ((l0.c0.f13057g != i23 || l0.c0.f13058h != i25 || l0.c0.f13059i != i27 || l0.c0.f13060j != i29) && u0.b.f17342o == 0) {
                    u0.d.C2(1);
                    l0.c0.f13061k = 4;
                    l0.b0.b(l0.c0.f13062l);
                }
                l0.c0.f13057g = i23;
                l0.c0.f13058h = i25;
                l0.c0.f13059i = i27;
                l0.c0.f13060j = i29;
                u0.d.D2(l0.c0.K0(bArr[i22] & 255));
                u0.d.E2(l0.c0.K0(bArr[i24] & 255));
                u0.d.F2(l0.c0.K0(bArr[i26] & 255));
                u0.d.G2(l0.c0.K0(bArr[i28] & 255));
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
                st.z0(3, (b5 >> 4) & 1);
                st.z0(4, (b5 >> 5) & 1);
                st.z0(5, (b5 >> 3) & 1);
                if ((bArr[i2 + 3] & 255) != 32) {
                    st.a(0);
                } else {
                    st.a(1);
                }
                break;
            default:
                switch (b2) {
                    case 112:
                        int i30 = i2 + 2;
                        st.z0(109, (bArr[i30] >> 7) & 1);
                        st.z0(110, (bArr[i30] >> 6) & 1);
                        st.z0(111, (bArr[i30] >> 5) & 1);
                        st.z0(112, (bArr[i30] >> 4) & 1);
                        st.z0(113, (bArr[i30] >> 3) & 1);
                        st.z0(114, (bArr[i30] >> 2) & 1);
                        st.z0(115, (bArr[i30] >> 1) & 1);
                        st.z0(116, (bArr[i30] >> 0) & 1);
                        st.z0(117, ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 3] & 255));
                        st.z0(118, ((bArr[i2 + 6] << 8) & 65280) | (bArr[i2 + 5] & 255));
                        st.z0(119, ((bArr[i2 + 8] << 8) & 65280) | (bArr[i2 + 7] & 255));
                        st.z0(120, (65280 & (bArr[i2 + 10] << 8)) | (255 & bArr[i2 + 9]));
                        int i31 = i2 + 11;
                        st.z0(121, (bArr[i31] >> 7) & 1);
                        st.z0(122, (bArr[i31] >> 6) & 1);
                        st.z0(123, (bArr[i31] >> 5) & 1);
                        st.z0(124, (bArr[i31] >> 4) & 1);
                        break;
                    case 113:
                        st.z0(125, ((bArr[i2 + 3] << 8) & 65280) | (bArr[i2 + 2] & 255));
                        st.z0(126, ((bArr[i2 + 5] << 8) & 65280) | (bArr[i2 + 4] & 255));
                        st.z0(127, (bArr[i2 + 6] & 255) | ((bArr[i2 + 8] << 16) & Spanned.SPAN_PRIORITY) | ((bArr[i2 + 7] << 8) & 65280));
                        break;
                    case 114:
                        st.z0(128, ((bArr[i2 + 3] << 8) & 65280) | (bArr[i2 + 2] & 255));
                        st.z0(129, bArr[i2 + 4] & 255);
                        break;
                    default:
                        switch (b2) {
                            case 116:
                                int i32 = i2 + 2;
                                st.z0(130, (bArr[i32] >> 4) & 1);
                                st.z0(131, (bArr[i32] >> 3) & 1);
                                st.z0(132, (bArr[i32] >> 2) & 1);
                                st.z0(133, (bArr[i32] >> 1) & 1);
                                st.z0(134, (bArr[i32] >> 0) & 1);
                                int i33 = i2 + 3;
                                st.z0(135, (bArr[i33] >> 0) & 7);
                                st.z0(136, (bArr[i33] >> 3) & 7);
                                st.z0(137, (bArr[i33] >> 6) & 3);
                                int i34 = i2 + 4;
                                st.z0(138, (bArr[i34] >> 0) & 3);
                                st.z0(139, (bArr[i34] >> 2) & 3);
                                st.z0(140, (bArr[i34] >> 4) & 3);
                                st.z0(141, (bArr[i34] >> 6) & 1);
                                int i35 = i2 + 5;
                                st.z0(142, (bArr[i35] >> 0) & 7);
                                st.z0(143, (bArr[i35] >> 3) & 1);
                                int i36 = i2 + 6;
                                st.z0(144, (bArr[i36] >> 0) & 1);
                                st.z0(145, (bArr[i36] >> 1) & 7);
                                st.z0(146, (bArr[i36] >> 4) & 7);
                                int i37 = i2 + 7;
                                st.z0(150, (bArr[i37] >> 0) & 1);
                                st.z0(151, (bArr[i37] >> 1) & 1);
                                st.z0(152, (bArr[i37] >> 2) & 1);
                                st.z0(153, (bArr[i37] >> 3) & 1);
                                st.z0(154, (bArr[i37] >> 4) & 1);
                                st.z0(155, (bArr[i37] >> 5) & 1);
                                st.z0(156, (bArr[i37] >> 6) & 1);
                                int i38 = i2 + 8;
                                st.z0(157, (bArr[i38] >> 0) & 1);
                                st.z0(158, (bArr[i38] >> 1) & 1);
                                st.z0(159, (bArr[i38] >> 2) & 1);
                                st.z0(160, (bArr[i38] >> 4) & 3);
                                st.z0(161, (bArr[i38] >> 6) & 3);
                                break;
                            case 117:
                                st.z0(147, bArr[i2 + 2] & 255);
                                break;
                            case 118:
                                int i39 = i2 + 2;
                                st.z0(148, (bArr[i39] >> 0) & 1);
                                st.z0(149, (bArr[i39] >> 1) & 1);
                                st.z0(162, (bArr[i39] >> 2) & 3);
                                st.z0(163, (bArr[i39] >> 4) & 3);
                                break;
                        }
                        break;
                }
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f11126k);
        l0.b0.p0(this.f11127l);
        h0.d.f2525c.d(this.f11128m);
        h0.d.f2523a.d(this.f11128m);
        st.r0(this.f11133r);
        y0.g.f18089d.d(this.f11134s);
        y0.g.f18090e.d(this.f11134s);
        w0.e.f17810a.d(this.f11133r);
        w0.e.f17814e.d(this.f11133r);
        st.r0(this.f11124i);
        st.q0(this.f11123h);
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
            z.k.s(227, 224, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 1) {
            z.k.s(227, 144, 1, iArr[0]);
            return;
        }
        if (i2 == 2) {
            z.k.s(227, 228, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 3) {
            z.k.s(227, 131, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 4) {
            z.k.s(227, 229, 1, iArr[0]);
            return;
        }
        if (i2 == 5) {
            z.k.s(227, 141, 2, iArr[0], iArr[1]);
        } else if (i2 == 1003 && iArr != null && iArr.length > 0) {
            z.k.s(227, -28, 2, 36, 1);
        }
    }

    public final void a3() {
        int[] iArr = new int[10];
        int i2 = 0;
        iArr[0] = 192;
        iArr[1] = 8;
        b3(iArr);
        int i3 = u0.b.D;
        if (i3 == 1) {
            int i4 = w0.d.f17792i;
            int i5 = w0.d.f17793j & 255;
            int i6 = w0.d.f17791h;
            if (i6 == 65536) {
                iArr[4] = 1;
            } else if (i6 == 65537) {
                iArr[4] = 2;
            } else if (i6 == 65538) {
                iArr[4] = 0;
            } else if (i6 == 0 || i6 == 1) {
                iArr[4] = 16;
            }
            iArr[5] = i4 & 255;
            iArr[6] = (i4 >> 8) & 255;
            iArr[7] = (i5 % 6) + 1;
            iArr[8] = 0;
            iArr[9] = 0;
        } else if (i3 != 4) {
            if (i3 == 8 || i3 == 9) {
                int i7 = u0.b.v3;
                iArr[4] = i7 & 255;
                iArr[5] = (i7 >> 8) & 255;
                int i8 = u0.b.u3;
                iArr[6] = i8 & 255;
                iArr[7] = (i8 >> 8) & 255;
                int i9 = u0.b.w3;
                iArr[8] = i9 / 60;
                iArr[9] = i9 % 60;
            }
        } else if (o0.e.H == 1) {
            iArr[4] = 0;
            iArr[5] = o0.e.B & 255;
            iArr[6] = o0.e.C & 255;
            int i10 = o0.e.f16789r;
            iArr[7] = i10 / BatchedScanSettings.MAX_INTERVAL_SEC;
            iArr[8] = (i10 % BatchedScanSettings.MAX_INTERVAL_SEC) / 60;
            iArr[9] = i10 % 60;
        } else {
            int i11 = o0.e.C;
            iArr[4] = i11 & 255;
            iArr[5] = (i11 >> 8) & 255;
            int i12 = o0.e.B;
            iArr[6] = i12 & 255;
            iArr[7] = (i12 >> 8) & 255;
            int i13 = o0.e.f16789r;
            iArr[8] = i13 / 60;
            iArr[9] = i13 % 60;
        }
        int[] iArr2 = new int[11];
        iArr2[0] = 227;
        while (i2 < 10) {
            int i14 = i2 + 1;
            iArr2[i14] = iArr[i2];
            i2 = i14;
        }
        z.k.s(iArr2);
    }

    public final void b3(int[] iArr) {
        if (iArr == null || iArr.length < 3) {
            return;
        }
        switch (u0.b.D) {
            case 1:
                iArr[2] = 1;
                iArr[3] = 1;
                break;
            case 2:
                iArr[2] = 11;
                iArr[3] = 0;
                break;
            case 3:
                iArr[2] = 11;
                iArr[3] = 0;
                break;
            case 4:
                int i2 = o0.e.H;
                if (i2 == 1) {
                    iArr[2] = 2;
                    iArr[3] = 16;
                } else if (i2 == 2) {
                    iArr[2] = 8;
                    iArr[3] = 17;
                } else if (i2 == 3) {
                    iArr[2] = 8;
                    iArr[3] = 17;
                }
                break;
            case 5:
                iArr[2] = 7;
                iArr[3] = 48;
                break;
            case 6:
                iArr[2] = 3;
                iArr[3] = 0;
                break;
            case 7:
                iArr[2] = 6;
                iArr[3] = 18;
                break;
            case 8:
            case 10:
                iArr[2] = 8;
                iArr[3] = 16;
                break;
            case 9:
            default:
                iArr[2] = 0;
                iArr[3] = 0;
                break;
        }
    }

    public final void c3() {
        int i2 = 0;
        int[] iArr = {196, 1, y0.f.C0};
        if (y0.f.f18050i == 1 || y0.f.C0 == 0) {
            iArr[2] = 128;
        }
        if (y0.f.C0 > 36) {
            iArr[2] = 36;
        }
        int[] iArr2 = new int[4];
        iArr2[0] = 227;
        while (i2 < 3) {
            int i3 = i2 + 1;
            iArr2[i3] = iArr[i2];
            i2 = i3;
        }
        z.k.s(iArr2);
    }

    public final void m3(int i2, String str) {
        if (str == null) {
            return;
        }
        char[] charArray = str.toCharArray();
        int[] iArr = new int[charArray.length + 5];
        iArr[0] = -29;
        iArr[1] = -59;
        iArr[2] = (byte) (charArray.length + 2);
        iArr[3] = (byte) i2;
        iArr[4] = 1;
        for (int i3 = 0; i3 < str.length(); i3++) {
            iArr[5 + i3] = (byte) charArray[i3];
        }
        z.k.s(iArr);
    }
}
