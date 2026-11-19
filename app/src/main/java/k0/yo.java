package k0;

import android.drm.DrmManagerClient;
import android.net.ProxyProperties;
import android.os.SystemProperties;
import android.provider.CalendarContract;
import android.text.format.DateFormat;
import android.text.format.Time;
import android.util.Log;
import app.App;
import java.util.Locale;
import util.log.LogType;

/* JADX INFO: loaded from: classes2.dex */
public class yo extends nt {
    public static int B = 0;
    public static int C = 0;
    public static int D = 0;
    public static int E = 0;
    public static int F = 0;
    public static int G = 50;
    public static int H = 128;
    public static int I = 128;
    public static int J = 128;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12650c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f12651d = {new int[]{1, 1}, new int[]{2, 24}, new int[]{3, 54}, new int[]{4, 0}, new int[]{5, 63}, new int[]{6, 2}, new int[]{7, 32}, new int[]{8, 33}, new int[]{9, 34}, new int[]{10, 35}, new int[]{18, 3}, new int[]{19, 4}, new int[]{20, 7}, new int[]{21, 8}, new int[]{80, 18}, new int[]{81, 26}, new int[]{32, 12}, new int[]{33, 13}, new int[]{48, 29}, new int[]{49, 30}, new int[]{50, 31}, new int[]{51, 34}, new int[]{52, 35}, new int[]{53, 32}, new int[]{54, 33}, new int[]{55, -1}, new int[]{56, -1}, new int[]{57, -1}, new int[]{58, -1}, new int[]{59, 6}, new int[]{60, 5}, new int[]{61, -1}, new int[]{62, -1}, new int[]{63, -1}, new int[]{64, 62}, new int[]{65, 5}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12652e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12653f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f12654g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f12655h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f12656i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Runnable f12657j = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Runnable f12658k = new b();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f12659l = 7;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f12660m = 8;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f12661n = 9;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f12662o = 14;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f12663p = 18;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f12664q = 19;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f12665r = 20;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f12666s = 21;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f12667t = 22;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public o1.g0 f12668u = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f12669v = ProxyProperties.LOCAL_EXCL_LIST;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Runnable f12670w = new c();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Runnable f12671x = new d();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Runnable f12672y = new e();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Runnable f12673z = new f();
    public Runnable A = new g();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(yo.this.f12658k);
            yo.this.f12656i = 5;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            yo yoVar = yo.this;
            int i2 = yoVar.f12656i - 1;
            yoVar.f12656i = i2;
            if (i2 <= 0) {
                l0.b0.p0(yoVar.f12658k);
                yo.this.f12656i = 5;
                return;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            if (u0.b.f17301a0 == 1) {
                yo yoVar2 = yo.this;
                yoVar2.i3(yoVar2.f12668u.b(18, 0), yo.this.f12668u.b(19, 50), yo.this.f12668u.b(20, 128), yo.this.f12668u.b(21, 128), yo.this.f12668u.b(22, 128));
                yo yoVar3 = yo.this;
                yoVar3.m3(yoVar3.f12668u.b(7, 0));
                yo yoVar4 = yo.this;
                yoVar4.j3(yoVar4.f12668u.b(14, 0));
                z.k.s(227, 144, 2, 48, 0);
                int i3 = pt.f9191a;
                if (i3 == 2359749) {
                    z.k.s(227, 198, 2, 14, 0);
                } else if (i3 == 8192455) {
                    z.k.s(227, 198, 2, 14, 2);
                } else {
                    if (i3 != 8257991) {
                        return;
                    }
                    z.k.s(227, 198, 2, 14, 1);
                }
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z2;
            if (!yo.this.f12669v.equals(h0.c.f2498h)) {
                yo.this.f12669v = h0.c.f2498h;
                if (yo.this.f12669v == null) {
                    yo.this.f12669v = ProxyProperties.LOCAL_EXCL_LIST;
                } else {
                    z2 = yo.this.f12669v.isEmpty() ? false : true;
                }
            }
            if (z2) {
                yo yoVar = yo.this;
                yoVar.n3(yoVar.f12669v);
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2;
            int i3 = u0.b.D;
            if (i3 == 1) {
                i2 = 1;
            } else if (i3 != 4) {
                switch (i3) {
                    case 8:
                    case 9:
                    case 10:
                        i2 = 3;
                        break;
                    default:
                        i2 = 7;
                        break;
                }
            } else {
                i2 = 2;
            }
            z.k.s(227, -126, 1, u0.b.f17301a0 != 0 ? i2 : 7);
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2;
            if (u0.b.D == 1) {
                int i3 = w0.d.f17793j;
                int i4 = i3 % 6;
                if (i4 == 0 && i3 != 0) {
                    i4 = 6;
                }
                int i5 = w0.d.f17791h;
                if (i5 != 0 && i5 != 1) {
                    switch (i5) {
                        case 65536:
                        case 65537:
                        case 65538:
                        default:
                            i2 = 0;
                            break;
                    }
                } else {
                    i2 = 1;
                }
                a.f.p().t(LogType.CANBUS, "APP_ID_RADIO  --> band  = " + i2 + "--- channel = " + i4 + "--- DataRadio.sFreq = " + w0.d.f17792i);
                int i6 = w0.d.f17792i;
                z.k.s(227, -125, 4, i2, i4, (byte) ((i6 >> 8) & 255), (byte) (i6 & 255));
            }
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = u0.b.D;
            if (i2 == 8 || i2 == 9 || i2 == 10) {
                int i3 = u0.b.u3;
                z.k.s(227, -122, 2, (i3 >> 8) & 255, i3 % 255);
            }
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            z.k.s(227, -121, 6, time.year + DrmManagerClient.ERROR_UNKNOWN, (byte) (time.month + 1), (byte) time.monthDay, time.hour, time.minute, (byte) (!DateFormat.is24HourFormat(App.c()) ? 1 : 0));
        }
    }

    public static int a3(int i2) {
        switch (i2) {
            case 1:
                return 9;
            case 2:
                return 7;
            case 3:
                return 5;
            case 4:
                return 3;
            case 5:
                return 2;
            case 6:
                return 1;
            case 7:
                return 0;
            default:
                return 15;
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x002d  */
    @Override // k0.nt
    public void S2() {
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8832i = 0;
        otVar.f8830g = 1;
        otVar.f8838o = 0;
        otVar.f8835l = 0;
        int i2 = pt.f9191a;
        if (i2 == 5636552) {
            otVar.f8832i = 1;
            otVar.f8835l = 1;
        } else if (i2 == 8192455) {
            otVar.f8832i = 1;
        } else if (i2 == 10027463) {
            otVar.f8832i = 1;
            otVar.f8835l = 1;
        }
        if (App.c().getResources().getConfiguration().orientation == 1) {
            this.f8513a.f8832i = 0;
        }
        this.f12668u.a();
        u0.c.f17381m.a(this.f12657j, 1);
        int i3 = pt.f9191a;
        if (i3 == 5636552 || i3 == 10027463) {
            return;
        }
        w0.e.f17810a.a(this.f12672y, 1);
        w0.e.f17814e.a(this.f12672y, 1);
        w0.e.f17811b.a(this.f12672y, 1);
        u0.c.f17387s.a(this.f12673z, 1);
        u0.c.f17369a.a(this.f12671x, 1);
        h0.d.f2525c.a(this.f12670w, 1);
        st.A(this.A);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        byte b2 = bArr[i2];
        if (b2 == 1) {
            if (pt.a()) {
                int i12 = bArr[i2 + 2] & 255;
                this.f12650c = i12;
                int i13 = 0;
                while (true) {
                    iArr = this.f12651d;
                    if (i13 >= iArr.length) {
                        break;
                    }
                    int i14 = this.f12650c;
                    if (i14 == iArr[i13][0]) {
                        if (i14 == 0) {
                            break;
                        }
                        this.f12649b = i13;
                        break;
                    }
                    i13++;
                }
                if (i12 != 0) {
                    if (i13 < iArr.length) {
                        l0.b0.l0(iArr[i13][1], 0);
                        return;
                    }
                    return;
                } else {
                    int i15 = this.f12649b;
                    if (i15 < iArr.length && i15 != 255) {
                        l0.b0.l0(iArr[i15][1], 1);
                    }
                    this.f12649b = 255;
                    return;
                }
            }
            return;
        }
        if (b2 == 2) {
            int i16 = i2 + 2;
            byte b3 = bArr[i16];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(1, (b3 >> 6) & 1);
                st.z0(2, (b3 >> 7) & 1);
            } else {
                st.z0(1, (b3 >> 7) & 1);
                st.z0(2, (b3 >> 6) & 1);
            }
            st.z0(4, (b3 >> 4) & 1);
            st.z0(3, (b3 >> 5) & 1);
            st.z0(5, (b3 >> 3) & 1);
            l0.c0.a((bArr[i16] >> 1) & 1, (bArr[i16] >> 2) & 1, 0);
            int i17 = i2 + 3;
            if (this.f12653f == ((bArr[i17] >> 7) & 1) && this.f12652e == ((bArr[i16] >> 0) & 1)) {
                return;
            }
            int i18 = (bArr[i17] >> 7) & 1;
            this.f12653f = i18;
            int i19 = (bArr[i16] >> 0) & 1;
            this.f12652e = i19;
            if (u0.b.f17352r0 == 0) {
                if (i18 == 1 || i19 == 1) {
                    if (!this.f12655h && !o1.u.a0()) {
                        this.f12655h = true;
                        SystemProperties.set("persist.lesc.video.ignore", "true");
                        a.i.a0(200L);
                        o1.u.z();
                        float f2 = y0.f.f18080x == 0 ? ((y0.f.f18032c * y0.f.R) / y0.f.S) + 0.5f : 0.0f;
                        this.f12654g = y0.f.f18032c;
                        y0.h.t0((int) f2);
                    }
                    u0.d.C2(0);
                    return;
                }
                if (i18 == 0 && i19 == 0) {
                    if (this.f12655h && o1.u.a0()) {
                        y0.h.t0(this.f12654g);
                        a.i.a0(100L);
                        o1.u.k();
                        a.i.a0(350L);
                        SystemProperties.set("persist.lesc.video.ignore", "false");
                    }
                    this.f12655h = false;
                    return;
                }
                return;
            }
            return;
        }
        if (b2 != 3) {
            if (b2 == 5) {
                int i20 = bArr[i2 + 2] & 255;
                if (i20 == 255 || i20 == 0) {
                    u0.d.A3(0);
                    return;
                } else {
                    u0.d.B3((pt.f9203g[37] == 1 || SystemProperties.getInt("persist.fyt.temperature", 0) == 1) ? (((i20 * 9) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR) | 268435456) & (-1) : (i20 * 5) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR);
                    return;
                }
            }
            if (b2 == 9) {
                int i21 = i2 + 2;
                st.z0(29, (bArr[i21] >> 4) & 15);
                st.z0(30, (bArr[i21] >> 0) & 15);
                return;
            }
            if (b2 == 48) {
                st.M(new String(bArr, i2 + 2, i3 - 2));
                return;
            }
            if (b2 == 13) {
                st.m(bArr[i2 + 2], 0, 128, true, 127);
                return;
            }
            if (b2 == 14) {
                int i22 = i2 + 2;
                int i23 = bArr[i22] & 255;
                int i24 = bArr[i22] & 255;
                int i25 = i2 + 3;
                int i26 = bArr[i25] & 255;
                int i27 = bArr[i25] & 255;
                if (i23 == 0 && i24 == 0 && i26 == 0 && i27 == 0) {
                    u0.d.C2(0);
                } else if ((l0.c0.f13057g != i23 || l0.c0.f13058h != i24 || l0.c0.f13059i != i26 || l0.c0.f13060j != i27) && u0.b.f17342o == 0) {
                    u0.d.C2(1);
                    l0.c0.f13061k = 4;
                    l0.b0.b(l0.c0.f13062l);
                }
                l0.c0.f13057g = i23;
                l0.c0.f13058h = i24;
                l0.c0.f13059i = i26;
                l0.c0.f13060j = i27;
                u0.d.D2(a3(bArr[i22] & 255));
                u0.d.E2(a3(bArr[i22] & 255));
                u0.d.F2(a3(bArr[i25] & 255));
                u0.d.G2(a3(bArr[i25] & 255));
                int i28 = i2 + 4;
                u0.d.R2(a3(bArr[i28] & 255));
                u0.d.S2(a3(bArr[i28] & 255));
                int i29 = i2 + 5;
                u0.d.T2(a3(bArr[i29] & 255));
                u0.d.U2(a3(bArr[i29] & 255));
                return;
            }
            switch (b2) {
                case 55:
                    int i30 = i2 + 2;
                    if ((bArr[i30] & 255) != 0) {
                        st.a(1);
                    } else {
                        st.a(0);
                    }
                    st.z0(117, bArr[i30] & 255);
                    break;
                case 56:
                    int i31 = i2 + 2;
                    st.z0(103, (bArr[i31] >> 7) & 1);
                    st.z0(104, (bArr[i31] >> 6) & 1);
                    st.z0(105, (bArr[i31] >> 3) & 7);
                    st.z0(106, (bArr[i31] >> 0) & 7);
                    st.z0(107, bArr[i2 + 3] & 255);
                    st.z0(108, bArr[i2 + 4] & 255);
                    st.z0(109, bArr[i2 + 5] & 255);
                    st.z0(110, bArr[i2 + 6] & 255);
                    st.z0(111, bArr[i2 + 7] & 255);
                    st.z0(112, bArr[i2 + 8] & 255);
                    st.z0(113, bArr[i2 + 9] & 255);
                    st.z0(114, bArr[i2 + 10] & 255);
                    st.z0(115, bArr[i2 + 11] & 255);
                    st.z0(116, bArr[i2 + 12] & 255);
                    break;
                case 57:
                    int i32 = i2 + 2;
                    st.z0(118, (bArr[i32] >> 7) & 1);
                    st.z0(119, (bArr[i32] >> 6) & 1);
                    st.z0(120, (bArr[i32] >> 5) & 1);
                    st.z0(121, (bArr[i32] >> 4) & 1);
                    st.z0(122, (bArr[i32] >> 3) & 1);
                    st.z0(123, (bArr[i32] >> 2) & 1);
                    st.z0(124, (bArr[i32] >> 1) & 1);
                    st.z0(125, (bArr[i32] >> 0) & 1);
                    int i33 = i2 + 3;
                    st.z0(126, (bArr[i33] >> 7) & 1);
                    st.z0(127, (bArr[i33] >> 4) & 7);
                    st.z0(128, (bArr[i33] >> 2) & 3);
                    int i34 = i2 + 4;
                    st.z0(129, (3 & (bArr[i33] >> 0)) | (4 & ((bArr[i34] & 2) << 1)));
                    st.z0(130, (bArr[i34] >> 5) & 7);
                    st.z0(131, (bArr[i34] >> 2) & 7);
                    break;
            }
            return;
        }
        int i35 = i2 + 2;
        st.z0(10, (bArr[i35] >> 7) & 1);
        st.z0(13, (bArr[i35] >> 6) & 1);
        st.z0(12, (bArr[i35] >> 5) & 1);
        st.z0(16, (bArr[i35] >> 4) & 1);
        st.z0(57, (bArr[i35] >> 3) & 1);
        st.z0(15, (bArr[i35] >> 2) & 1);
        st.z0(11, (bArr[i35] >> 1) & 1);
        st.z0(37, (bArr[i35] >> 0) & 1);
        int i36 = i2 + 3;
        switch ((bArr[i36] >> 4) & 15) {
            case 0:
                i4 = 0;
                i5 = 0;
                i6 = 1;
                i7 = 1;
                break;
            case 1:
                i4 = 0;
                i6 = 1;
                i7 = i6;
                i5 = i7;
                break;
            case 2:
                i4 = 0;
                i7 = 0;
                i6 = 1;
                i5 = 1;
                break;
            case 3:
                i4 = 0;
                i6 = 0;
                i7 = 0;
                i5 = 1;
                break;
            case 4:
                i4 = 0;
                i6 = 0;
                i7 = 1;
                i5 = i7;
                break;
            case 5:
                i4 = 0;
                i6 = 0;
                i5 = 0;
                i7 = 1;
                break;
            case 6:
                i4 = 0;
                i7 = 0;
                i5 = 0;
                i6 = 1;
                break;
            case 7:
                i6 = 0;
                i7 = 0;
                i5 = 0;
                i4 = 1;
                break;
            default:
                i4 = 0;
                i6 = 0;
                i7 = i6;
                i5 = i7;
                break;
        }
        st.z0(49, i4);
        st.z0(18, i6);
        st.z0(19, i7);
        st.z0(20, i5);
        st.z0(21, (bArr[i36] >> 0) & 15);
        int i37 = i2 + 4;
        int i38 = bArr[i37] & 255;
        int i39 = i2 + 5;
        int i40 = bArr[i39] & 255;
        if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
            i38 = bArr[i39] & 255;
            i40 = bArr[i37] & 255;
        }
        if (i38 == 0) {
            st.z0(27, -2);
        } else if (i38 == 14) {
            st.z0(27, -3);
        } else if (i38 < 1 || i38 > 13) {
            st.z0(27, -1);
        } else {
            st.z0(27, i38);
        }
        if (i40 == 0) {
            st.z0(28, -2);
        } else if (i40 == 14) {
            st.z0(28, -3);
        } else if (i40 < 1 || i40 > 13) {
            st.z0(28, -1);
        } else {
            st.z0(28, i40);
        }
        switch ((bArr[i2 + 6] >> 4) & 15) {
            case 0:
                i8 = 0;
                i9 = 0;
                i10 = 1;
                i11 = 1;
                break;
            case 1:
                i8 = 0;
                i10 = 1;
                i11 = i10;
                i9 = i11;
                break;
            case 2:
                i8 = 0;
                i11 = 0;
                i10 = 1;
                i9 = 1;
                break;
            case 3:
                i8 = 0;
                i10 = 0;
                i11 = 0;
                i9 = 1;
                break;
            case 4:
                i8 = 0;
                i10 = 0;
                i11 = 1;
                i9 = i11;
                break;
            case 5:
                i8 = 0;
                i10 = 0;
                i9 = 0;
                i11 = 1;
                break;
            case 6:
                i8 = 0;
                i11 = 0;
                i9 = 0;
                i10 = 1;
                break;
            case 7:
                i10 = 0;
                i11 = 0;
                i9 = 0;
                i8 = 1;
                break;
            default:
                i8 = 0;
                i10 = 0;
                i11 = i10;
                i9 = i11;
                break;
        }
        st.z0(50, i8);
        st.z0(22, i10);
        st.z0(23, i11);
        st.z0(24, i9);
        int i41 = pt.f9191a;
        if (i41 == 10027463 || i41 == 5636552) {
            st.z0(55, (bArr[i2 + 7] >> 7) & 1);
        } else {
            st.z0(80, bArr[i2 + 7] & 255);
        }
    }

    @Override // k0.nt
    public void W2() {
        this.f12668u.j();
        u0.c.f17381m.d(this.f12657j);
        st.r0(this.A);
        l0.b0.p0(this.f12658k);
        w0.e.f17810a.d(this.f12672y);
        w0.e.f17814e.d(this.f12672y);
        w0.e.f17811b.d(this.f12672y);
        u0.c.f17387s.d(this.f12673z);
        u0.c.f17369a.d(this.f12671x);
        h0.d.f2525c.d(this.f12670w);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 136) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        switch (i2) {
            case 0:
                z.k.s(227, 144, 2, iArr[0], iArr[1]);
                break;
            case 1:
                z.k.s(227, 136, 1, iArr[0]);
                break;
            case 2:
                z.k.s(227, 198, 2, iArr[0], iArr[1]);
                break;
            case 3:
                z.k.s(227, 192, 1, iArr[0]);
                break;
            case 4:
                if ((iArr[0] & 255) == 254) {
                    m3(iArr[1]);
                } else if ((iArr[0] & 255) == 249) {
                    j3(iArr[1]);
                }
                break;
            case 5:
                l3(iArr[0]);
                k3(iArr[1]);
                break;
            case 6:
                if (pt.U == 1) {
                    o1.x.x(pt.f9201f, 1001, iArr[0]);
                }
                break;
            case 7:
                i3(iArr[0], iArr[1], iArr[2], iArr[3], iArr[4]);
                break;
            case 8:
                z.k.s(227, 200, 5, iArr[0], iArr[1], iArr[2], iArr[3], iArr[4]);
                break;
        }
    }

    public final void i3(int i2, int i3, int i4, int i5, int i6) {
        st.z0(98, i2);
        st.z0(99, i3);
        st.z0(100, i4);
        st.z0(101, i5);
        st.z0(102, i6);
        z.k.s(227, 153, 5, i2, i3, i4, i5, i6);
        F = i2;
        int iB = this.f12668u.b(18, 0);
        int i7 = F;
        if (iB != i7) {
            this.f12668u.g(18, i7);
        }
        G = i3;
        int iB2 = this.f12668u.b(19, 0);
        int i8 = G;
        if (iB2 != i8) {
            this.f12668u.g(19, i8);
        }
        H = i4;
        int iB3 = this.f12668u.b(20, 0);
        int i9 = H;
        if (iB3 != i9) {
            this.f12668u.g(20, i9);
        }
        I = i5;
        int iB4 = this.f12668u.b(21, 0);
        int i10 = I;
        if (iB4 != i10) {
            this.f12668u.g(21, i10);
        }
        J = i6;
        int iB5 = this.f12668u.b(22, 0);
        int i11 = J;
        if (iB5 != i11) {
            this.f12668u.g(22, i11);
        }
    }

    public final void j3(int i2) {
        st.z0(135, i2);
        Log.v("zed", "update   U_CAR_BENZ_TYPE = " + i2);
        E = i2;
        int iB = this.f12668u.b(14, 0);
        int i3 = E;
        if (iB != i3) {
            this.f12668u.g(14, i3);
        }
    }

    public final void k3(int i2) {
        st.z0(133, 65535 & i2);
        D = i2;
        if (this.f12668u.b(9, 0) != D) {
            SystemProperties.set("persist.sys.height", String.format(Locale.US, "%d", Integer.valueOf(D)));
            this.f12668u.g(9, D);
        }
    }

    public final void l3(int i2) {
        st.z0(132, 65535 & i2);
        C = i2;
        if (this.f12668u.b(8, 0) != C) {
            SystemProperties.set("persist.sys.width", String.format(Locale.US, "%d", Integer.valueOf(C)));
            this.f12668u.g(8, C);
        }
    }

    public final void m3(int i2) {
        st.z0(134, i2);
        B = i2;
        f1.q qVarE = f1.o.g().e(15);
        if (qVarE != null && (qVarE instanceof f1.l)) {
            int i3 = B;
            if (i3 == 0) {
                ((f1.l) qVarE).d0(-1);
            } else if (i3 == 1) {
                ((f1.l) qVarE).d0(222);
            } else if (i3 == 2) {
                ((f1.l) qVarE).d0(218);
            } else if (i3 == 3) {
                ((f1.l) qVarE).d0(219);
            }
        }
        int iB = this.f12668u.b(7, 0);
        int i4 = B;
        if (iB != i4) {
            this.f12668u.g(7, i4);
        }
    }

    public final void n3(String str) {
        if (str == null) {
            z.k.s(227, -123, 2, 0, 0);
            return;
        }
        byte[] bytes = str.getBytes();
        int length = bytes.length <= 30 ? bytes.length : 30;
        int[] iArr = new int[length + 5];
        iArr[0] = 227;
        iArr[1] = 133;
        iArr[2] = length + 2;
        iArr[3] = 1;
        if (length > 15) {
            iArr[4] = (15 & (length - 15)) | 240;
        } else {
            iArr[4] = (length << 4) & 240;
        }
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2 + 5] = bytes[i2];
        }
        if (u0.b.D == 12) {
            z.k.s(iArr);
        }
    }
}
