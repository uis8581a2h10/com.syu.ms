package k0;

import android.net.wifi.BatchedScanSettings;
import android.os.SystemProperties;
import android.provider.CalendarContract;
import android.text.format.DateFormat;
import android.text.format.Time;
import app.App;
import util.log.LogType;

/* JADX INFO: loaded from: classes2.dex */
public class on extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8712c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f8713d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{5, 29}, new int[]{6, 12}, new int[]{7, 2}, new int[]{8, 13}, new int[]{9, 18}, new int[]{10, 26}, new int[]{17, 31}, new int[]{18, 30}, new int[]{19, 1}, new int[]{20, -1}, new int[]{21, 5}, new int[]{22, 29}, new int[]{135, 0}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f8714e = new d();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f8715f = new e();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f8716g = new f();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f8717h = new g();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f8718i = new h();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Runnable f8719j = new i();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Runnable f8720k = new j();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f8721l = 0.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f8722m = 255;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f8723n = 255;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Runnable f8724o = new k();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Runnable f8725p = new l();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Runnable f8726q = new a();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f8727r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Runnable f8728s = new b();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Runnable f8729t = new c();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f8730u = 0;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            on.this.a3();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(on.this.f8729t);
            on.this.f8727r = 5;
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            on onVar = on.this;
            int i2 = onVar.f8727r - 1;
            onVar.f8727r = i2;
            if (i2 > 0) {
                z.k.s(227, 129, 1, u0.b.f17301a0);
            } else {
                l0.b0.p0(onVar.f8729t);
                on.this.f8727r = 5;
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            st.z0(143, u0.b.f17356t0);
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            st.z0(144, (int) (u0.b.e2 * 10000.0d));
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            st.z0(145, (int) (u0.b.f2 * 10000.0d));
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = h0.c.E;
            int i3 = 3;
            if (i2 != 3) {
                if (i2 != 4) {
                    i3 = i2 != 5 ? 0 : 2;
                } else {
                    i3 = 1;
                }
            }
            on.this.m3(i3, h0.c.f2498h);
            a.f.p().t(LogType.CANBUS, "Nissan  DataBt.sPhoneNumber  ===== " + h0.c.f2498h);
        }
    }

    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            on.this.l3((byte) 112, u0.b.l3);
        }
    }

    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            on.this.l3((byte) 113, u0.b.m3);
        }
    }

    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            String str = w0.d.H;
            if (str == null) {
                on.this.l3((byte) 112, "----");
            } else {
                on.this.l3((byte) 112, str);
            }
        }
    }

    public class k implements Runnable {
        public k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            on.this.f8721l = u0.b.f17354s0;
            if ((on.this.f8721l <= 7.5d && on.this.f8721l >= 0.0f) || (on.this.f8721l >= 352.5d && on.this.f8721l <= 360.0f)) {
                on.this.f8723n = 0;
            } else if (on.this.f8721l > 7.5d && on.this.f8721l < 22.5d) {
                on.this.f8723n = 1;
            } else if (on.this.f8721l >= 22.5d && on.this.f8721l <= 37.5d) {
                on.this.f8723n = 2;
            } else if (on.this.f8721l > 37.5d && on.this.f8721l < 52.5d) {
                on.this.f8723n = 3;
            } else if (on.this.f8721l >= 52.5d && on.this.f8721l <= 67.5d) {
                on.this.f8723n = 4;
            } else if (on.this.f8721l > 67.5d && on.this.f8721l < 82.5d) {
                on.this.f8723n = 5;
            } else if (on.this.f8721l >= 82.5d && on.this.f8721l <= 97.5d) {
                on.this.f8723n = 6;
            } else if (on.this.f8721l > 97.5d && on.this.f8721l < 112.5d) {
                on.this.f8723n = 7;
            } else if (on.this.f8721l > 112.5d && on.this.f8721l < 127.5d) {
                on.this.f8723n = 8;
            } else if (on.this.f8721l > 127.5d && on.this.f8721l < 142.5d) {
                on.this.f8723n = 9;
            } else if (on.this.f8721l > 142.5d && on.this.f8721l < 157.5d) {
                on.this.f8723n = 10;
            } else if (on.this.f8721l > 157.5d && on.this.f8721l < 172.5d) {
                on.this.f8723n = 11;
            } else if (on.this.f8721l > 172.5d && on.this.f8721l < 187.5d) {
                on.this.f8723n = 12;
            } else if (on.this.f8721l > 187.5d && on.this.f8721l < 202.5d) {
                on.this.f8723n = 13;
            } else if (on.this.f8721l > 202.5d && on.this.f8721l < 217.5d) {
                on.this.f8723n = 14;
            } else if (on.this.f8721l > 217.5d && on.this.f8721l < 232.5d) {
                on.this.f8723n = 15;
            } else if (on.this.f8721l > 232.5d && on.this.f8721l < 247.5d) {
                on.this.f8723n = 16;
            } else if (on.this.f8721l > 247.5d && on.this.f8721l < 262.5d) {
                on.this.f8723n = 17;
            } else if (on.this.f8721l > 262.5d && on.this.f8721l < 277.5d) {
                on.this.f8723n = 18;
            } else if (on.this.f8721l > 277.5d && on.this.f8721l < 292.5d) {
                on.this.f8723n = 19;
            } else if (on.this.f8721l > 292.5d && on.this.f8721l < 307.5d) {
                on.this.f8723n = 20;
            } else if (on.this.f8721l > 307.5d && on.this.f8721l < 322.5d) {
                on.this.f8723n = 21;
            } else if (on.this.f8721l > 325.5d && on.this.f8721l < 337.5d) {
                on.this.f8723n = 22;
            } else if (on.this.f8721l <= 337.5d || on.this.f8721l >= 352.5d) {
                on.this.f8723n = 0;
            } else {
                on.this.f8723n = 23;
            }
            if (on.this.f8723n != on.this.f8722m) {
                z.k.s(227, 145, 1, on.this.f8723n);
                st.z0(146, u0.b.f17354s0);
                on onVar = on.this;
                onVar.f8722m = onVar.f8723n;
            }
        }
    }

    public class l implements Runnable {
        public l() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2;
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            boolean zIs24HourFormat = DateFormat.is24HourFormat(App.c());
            if (!zIs24HourFormat && (i2 = time.hour) > 12) {
                time.hour = i2 - 12;
            }
            z.k.s(227, -56, 4, time.minute, time.hour, zIs24HourFormat ? 1 : 0, 0);
            int i3 = pt.f9195c;
            if (i3 == 212) {
                z.k.s(227, 226, 2, 0, 32);
            }
            switch (i3) {
                case 179:
                    z.k.s(227, 226, 2, 0, 0);
                    break;
                case 180:
                    z.k.s(227, 226, 2, 0, 1);
                    break;
                case 181:
                    z.k.s(227, 226, 2, 0, 2);
                    break;
                case 182:
                    z.k.s(227, 226, 2, 0, 16);
                    break;
            }
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        u0.c.f17381m.a(this.f8728s, 1);
        st.A(this.f8726q);
        w0.e.f17810a.a(this.f8726q, 1);
        w0.e.f17814e.a(this.f8726q, 1);
        u0.c.f17369a.a(this.f8726q, 1);
        st.A(this.f8725p);
        o1.h.f16860a.a(this.f8724o, 1);
        u0.c.f17383o.a(this.f8718i, 1);
        u0.c.f17384p.a(this.f8719j, 1);
        w0.e.f17812c.a(this.f8720k, 1);
        h0.d.f2525c.a(this.f8717h, 1);
        h0.d.f2523a.a(this.f8717h, 1);
        o1.h.f16862c.a(this.f8714e, 1);
        o1.h.f16863d.a(this.f8715f, 1);
        o1.h.f16864e.a(this.f8716g, 1);
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 1;
        otVar.f8833j = 0;
        otVar.f8838o = 0;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4;
        int i5;
        int i6;
        byte b2 = bArr[i2];
        if (b2 == -109) {
            st.z0(111, bArr[i2 + 2]);
            st.z0(112, bArr[i2 + 3]);
            st.z0(113, bArr[i2 + 4]);
            st.z0(114, bArr[i2 + 5]);
            st.z0(115, bArr[i2 + 6]);
            st.z0(116, bArr[i2 + 7]);
            st.z0(117, bArr[i2 + 8]);
            st.z0(118, bArr[i2 + 9]);
            st.z0(119, bArr[i2 + 10]);
        }
        if (b2 == -107) {
            int i7 = i2 + 2;
            st.z0(127, (bArr[i7] >> 7) & 1);
            st.z0(128, (bArr[i7] >> 6) & 1);
            st.z0(129, (bArr[i7] >> 5) & 1);
            int i8 = i2 + 3;
            st.z0(130, (bArr[i8] >> 7) & 1);
            st.z0(131, (bArr[i8] >> 5) & 3);
            st.z0(132, (bArr[i8] >> 4) & 1);
            st.z0(133, (bArr[i8] >> 0) & 15);
            int i9 = i2 + 4;
            st.z0(134, (bArr[i9] >> 7) & 1);
            st.z0(135, (bArr[i9] >> 6) & 1);
            st.z0(136, (bArr[i9] >> 4) & 1);
            st.z0(137, (bArr[i9] >> 3) & 1);
            st.z0(141, (bArr[i9] >> 2) & 1);
            st.z0(142, (bArr[i9] >> 1) & 1);
            st.z0(150, (bArr[i9] >> 0) & 1);
            int i10 = i2 + 5;
            st.z0(138, (bArr[i10] >> 4) & 15);
            st.z0(139, (bArr[i10] >> 0) & 15);
            return;
        }
        if (b2 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 64) {
            switch (bArr[i2 + 2]) {
                case 1:
                    if (u0.b.D == 1) {
                        w0.f.J(28, 30);
                    } else {
                        o1.u.x0();
                    }
                    break;
                case 2:
                    if (u0.b.D == 1) {
                        w0.f.J(28, 27);
                    } else {
                        o1.u.x0();
                    }
                    break;
                case 3:
                    if (u0.b.D == 1) {
                        w0.f.J(28, 28);
                    } else {
                        o1.u.x0();
                    }
                    break;
                case 5:
                case 6:
                case 10:
                    l0.b0.l0(54, 0);
                    l0.b0.l0(54, 1);
                    break;
                case 7:
                    l0.b0.l0(76, 0);
                    l0.b0.l0(76, 1);
                    break;
                case 8:
                    l0.b0.l0(53, 0);
                    l0.b0.l0(53, 1);
                    break;
                case 9:
                    if (u0.b.D == 1) {
                        int i11 = w0.d.f17791h;
                        if (i11 == 0 || i11 == 1) {
                            w0.f.J(28, 27);
                        } else if (i11 == 65536) {
                            w0.f.J(28, 28);
                        } else if (i11 == 65537) {
                            w0.f.J(28, 29);
                        } else if (i11 == 65538) {
                            w0.f.J(28, 27);
                        }
                    } else {
                        o1.u.x0();
                    }
                    break;
                case 11:
                    l0.b0.l0(9, 0);
                    l0.b0.l0(9, 1);
                    break;
            }
        }
        if (b2 == 77) {
            st.z0(147, ((bArr[i2 + 2] << 8) & 65280) | (bArr[i2 + 3] & 255));
            st.z0(148, (bArr[i2 + 5] & 255) | ((bArr[i2 + 4] << 8) & 65280));
            return;
        }
        if (b2 == 80) {
            byte b3 = bArr[i2 + 2];
            if (b3 == 1) {
                l0.b0.l0(18, 0);
                l0.b0.l0(18, 1);
                return;
            } else if (b3 == 2) {
                l0.b0.l0(26, 0);
                l0.b0.l0(26, 1);
                return;
            } else {
                if (b3 != 3) {
                    return;
                }
                l0.b0.l0(26, 0);
                l0.b0.l0(26, 1);
                return;
            }
        }
        if (b2 == 104) {
            st.z0(1032, ((bArr[i2 + 2] & 255) | ((bArr[i2 + 3] << 8) & 65280)) & 65535);
            return;
        }
        if (b2 == 106) {
            st.z0(1031, ((bArr[i2 + 2] & 255) | ((bArr[i2 + 3] << 8) & 65280)) & 65535);
            return;
        }
        if (b2 == 40) {
            byte b4 = bArr[i2 + 2];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(1, (b4 >> 7) & 1);
                st.z0(2, (b4 >> 6) & 1);
            } else {
                st.z0(1, (b4 >> 6) & 1);
                st.z0(2, (b4 >> 7) & 1);
            }
            st.z0(4, (b4 >> 5) & 1);
            st.z0(3, (b4 >> 4) & 1);
            st.z0(5, (b4 >> 3) & 1);
            st.z0(0, (b4 >> 2) & 1);
            return;
        }
        if (b2 == 41) {
            st.l(bArr[i2 + 3], bArr[i2 + 2], false, 5400);
            return;
        }
        switch (b2) {
            case 32:
                byte b5 = bArr[i2 + 2];
                byte b6 = bArr[i2 + 3];
                this.f8712c = b5 & 255;
                int i12 = 0;
                while (true) {
                    iArr = this.f8713d;
                    if (i12 < iArr.length) {
                        int i13 = this.f8712c;
                        if (i13 != iArr[i12][0]) {
                            i12++;
                        } else if (i13 != 0) {
                            this.f8711b = i12;
                        }
                    }
                }
                if (this.f8712c != 20) {
                    int i14 = b6 & 255;
                    if (i14 != 1) {
                        if (i14 == 0) {
                            int i15 = this.f8711b;
                            if (i15 < iArr.length && i15 != 255) {
                                l0.b0.l0(iArr[i15][1], 1);
                            }
                            this.f8711b = 255;
                        }
                    } else if (i12 < iArr.length) {
                        l0.b0.l0(iArr[i12][1], 0);
                    }
                    break;
                } else if ((b6 & 255) == 1 && !o1.u.S("com.syu.carlink")) {
                    o1.u.g("com.syu.carlink");
                    break;
                }
                break;
            case 33:
                int i16 = i2 + 2;
                switch ((bArr[i16] >> 5) & 7) {
                    case 1:
                        i4 = 0;
                        i5 = 0;
                        i6 = 1;
                        break;
                    case 2:
                        i4 = 0;
                        i6 = 1;
                        i5 = i6;
                        break;
                    case 3:
                        i4 = 0;
                        i6 = 0;
                        i5 = 1;
                        break;
                    case 4:
                        i6 = 0;
                        i4 = 1;
                        i5 = 1;
                        break;
                    case 5:
                        i6 = 0;
                        i5 = 0;
                        i4 = 1;
                        break;
                    case 6:
                        i5 = 0;
                        i4 = 1;
                        i6 = 1;
                        break;
                    case 7:
                        i4 = 1;
                        i6 = i4;
                        i5 = i6;
                        break;
                    default:
                        i4 = 0;
                        i6 = i4;
                        i5 = i6;
                        break;
                }
                st.z0(18, i4);
                st.z0(19, i6);
                st.z0(20, i5);
                st.z0(13, (bArr[i16] >> 4) & 1);
                if (((bArr[i16] >> 2) & 1) == 1) {
                    st.z0(12, 1);
                } else {
                    st.z0(12, 0);
                }
                st.z0(11, (bArr[i16] >> 1) & 1);
                st.z0(10, (bArr[i16] >> 0) & 1);
                int i17 = i2 + 3;
                st.z0(21, (bArr[i17] >> 4) & 15);
                st.z0(53, (bArr[i17] >> 3) & 1);
                st.z0(65, (bArr[i17] >> 2) & 1);
                st.z0(16, (bArr[i17] >> 1) & 1);
                st.z0(14, (bArr[i17] >> 0) & 1);
                int i18 = i2 + 4;
                st.z0(37, (bArr[i18] >> 1) & 1);
                int i19 = (bArr[i18] >> 2) & 63;
                if (i19 == 0) {
                    st.z0(27, -1);
                } else if (i19 <= 15) {
                    st.z0(27, -2);
                } else if (i19 >= 49) {
                    st.z0(27, -3);
                } else {
                    st.z0(27, (bArr[i18] >> 2) & 63);
                }
                int i20 = i2 + 5;
                int i21 = (bArr[i20] >> 2) & 63;
                if (i21 == 0) {
                    st.z0(28, -1);
                } else if (i21 <= 15) {
                    st.z0(28, -2);
                } else if (i21 >= 49) {
                    st.z0(28, -3);
                } else {
                    st.z0(28, (bArr[i20] >> 2) & 63);
                }
                int i22 = bArr[i2 + 6] & 255;
                if (i22 == 0 || i22 == 255) {
                    u0.d.A3(0);
                } else if (((bArr[i18] >> 1) & 1) != 1) {
                    u0.d.A3((i22 * 5) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR);
                } else {
                    u0.d.B3((268435456 | ((i22 * 10) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR)) & (-1));
                }
                break;
            case 34:
                u0.d.R2(l0.c0.d1(bArr[i2 + 2] & 255));
                u0.d.S2(l0.c0.d1(bArr[i2 + 3] & 255));
                u0.d.T2(l0.c0.d1(bArr[i2 + 4] & 255));
                u0.d.U2(l0.c0.d1(bArr[i2 + 5] & 255));
                break;
            case 35:
                int i23 = i2 + 2;
                int i24 = bArr[i23] & 255;
                int i25 = i2 + 3;
                int i26 = bArr[i25] & 255;
                int i27 = i2 + 4;
                int i28 = bArr[i27] & 255;
                int i29 = i2 + 5;
                int i30 = bArr[i29] & 255;
                if (i24 == 0 && i26 == 0 && i28 == 0 && i30 == 0) {
                    u0.d.C2(0);
                } else if ((l0.c0.f13057g != i24 || l0.c0.f13058h != i26 || l0.c0.f13059i != i28 || l0.c0.f13060j != i30) && u0.b.f17342o == 0) {
                    u0.d.C2(1);
                    l0.c0.f13061k = 4;
                    l0.b0.b(l0.c0.f13062l);
                }
                l0.c0.f13057g = i24;
                l0.c0.f13058h = i26;
                l0.c0.f13059i = i28;
                l0.c0.f13060j = i30;
                u0.d.D2(l0.c0.d1(bArr[i23] & 255));
                u0.d.E2(l0.c0.d1(bArr[i25] & 255));
                u0.d.F2(l0.c0.d1(bArr[i27] & 255));
                u0.d.G2(l0.c0.d1(bArr[i29] & 255));
                break;
            default:
                switch (b2) {
                    case 93:
                        int i31 = i2 + 2;
                        st.z0(110, (bArr[i31] >> 0) & 1);
                        st.z0(140, (bArr[i31] >> 1) & 1);
                        break;
                    case 94:
                        int i32 = i2 + 2;
                        st.z0(120, (bArr[i32] >> 7) & 1);
                        st.z0(121, (bArr[i32] >> 6) & 1);
                        st.z0(122, (bArr[i32] >> 5) & 1);
                        st.z0(123, (bArr[i32] >> 4) & 1);
                        st.z0(124, (bArr[i32] >> 3) & 1);
                        st.z0(125, (bArr[i32] >> 2) & 1);
                        st.z0(126, (bArr[i32] >> 1) & 1);
                        break;
                    case 95:
                        int i33 = i2 + 2;
                        st.z0(98, (bArr[i33] >> 7) & 1);
                        st.z0(99, (bArr[i33] >> 6) & 1);
                        st.z0(100, (bArr[i33] >> 5) & 1);
                        st.z0(101, (bArr[i33] >> 4) & 1);
                        st.z0(102, (bArr[i33] >> 3) & 1);
                        st.z0(103, (bArr[i33] >> 2) & 1);
                        st.z0(104, (bArr[i33] >> 1) & 1);
                        st.z0(105, (bArr[i33] >> 0) & 1);
                        st.z0(106, bArr[i2 + 3] & 255);
                        st.z0(107, bArr[i2 + 4] & 255);
                        st.z0(108, bArr[i2 + 5] & 255);
                        st.z0(109, bArr[i2 + 6] & 255);
                        break;
                }
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f8728s);
        l0.b0.p0(this.f8729t);
        st.r0(this.f8726q);
        w0.e.f17810a.d(this.f8726q);
        w0.e.f17814e.d(this.f8726q);
        u0.c.f17369a.d(this.f8726q);
        st.r0(this.f8725p);
        o1.h.f16860a.d(this.f8724o);
        u0.c.f17383o.d(this.f8718i);
        u0.c.f17384p.d(this.f8719j);
        w0.e.f17812c.d(this.f8720k);
        h0.d.f2525c.d(this.f8717h);
        h0.d.f2523a.d(this.f8717h);
        o1.h.f16862c.d(this.f8714e);
        o1.h.f16863d.d(this.f8715f);
        o1.h.f16864e.d(this.f8716g);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 151) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            z.k.s(227, 131, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 1) {
            z.k.s(227, 223, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 2) {
            z.k.s(227, 222, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 3) {
            z.k.s(227, 221, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 4) {
            z.k.s(227, 225, 5, iArr[0], iArr[1], iArr[2], iArr[3], iArr[4]);
            return;
        }
        if (i2 != 10) {
            return;
        }
        z.k.s(227, -35, 2, iArr[0], iArr[1]);
        if (iArr[0] == 2) {
            int i3 = this.f8730u + 1;
            this.f8730u = i3;
            st.z0(149, i3);
            if (this.f8730u > 2) {
                this.f8730u = 0;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x006b  */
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
            int i7 = i5 % 6;
            if (i7 != 0 || i5 == 0) {
                iArr[7] = i7;
            } else {
                iArr[7] = 6;
            }
            iArr[8] = 0;
            iArr[9] = 0;
        } else if (i3 == 3) {
            int i8 = u0.b.v3;
            iArr[4] = i8 & 255;
            iArr[5] = (i8 >> 8) & 255;
            int i9 = u0.b.u3;
            iArr[6] = i9 & 255;
            iArr[7] = (i9 >> 8) & 255;
            int i10 = u0.b.w3;
            iArr[8] = i10 / 60;
            iArr[9] = i10 % 60;
        } else if (i3 != 4) {
            if (i3 == 8 || i3 == 9) {
                int i11 = u0.b.v3;
                iArr[4] = i11 & 255;
                iArr[5] = (i11 >> 8) & 255;
                int i12 = u0.b.u3;
                iArr[6] = i12 & 255;
                iArr[7] = (i12 >> 8) & 255;
                int i13 = u0.b.w3;
                iArr[8] = i13 / 60;
                iArr[9] = i13 % 60;
            }
        } else if (o0.e.H == 1) {
            iArr[4] = 0;
            iArr[5] = o0.e.B & 255;
            iArr[6] = o0.e.C & 255;
            int i14 = o0.e.f16789r;
            iArr[7] = i14 / BatchedScanSettings.MAX_INTERVAL_SEC;
            iArr[8] = (i14 % BatchedScanSettings.MAX_INTERVAL_SEC) / 60;
            iArr[9] = i14 % 60;
        } else {
            int i15 = o0.e.C;
            iArr[4] = i15 & 255;
            iArr[5] = (i15 >> 8) & 255;
            int i16 = o0.e.B;
            iArr[6] = i16 & 255;
            iArr[7] = (i16 >> 8) & 255;
            int i17 = o0.e.f16789r;
            iArr[8] = i17 / 60;
            iArr[9] = i17 % 60;
        }
        int[] iArr2 = new int[11];
        iArr2[0] = 227;
        while (i2 < 10) {
            int i18 = i2 + 1;
            iArr2[i18] = iArr[i2];
            i2 = i18;
        }
        z.k.s(iArr2);
    }

    public final void b3(int[] iArr) {
        int i2;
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
                iArr[3] = 16;
                break;
            case 4:
                int i3 = o0.e.H;
                if (i3 == 1) {
                    iArr[2] = 2;
                    iArr[3] = 16;
                } else if (i3 == 2 || i3 == 3) {
                    iArr[2] = 9;
                    iArr[3] = 16;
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
            case 10:
                iArr[2] = 8;
                iArr[3] = 16;
                break;
            case 9:
                iArr[2] = 13;
                iArr[3] = 34;
                break;
            default:
                int i4 = u0.b.f17301a0;
                if (i4 == 0) {
                    iArr[2] = 0;
                    iArr[3] = 0;
                } else if (i4 == 1) {
                    iArr[2] = 7;
                    iArr[3] = 48;
                }
                break;
        }
        if (o1.s0.m("sys.carlink.type", 0) > 0) {
            if (o1.u.S("com.syu.carlink") || (i2 = u0.b.D) == 10 || i2 == 12) {
                iArr[2] = 15;
                iArr[3] = 0;
            }
        }
    }

    public final void l3(byte b2, String str) {
        if (str == null) {
            str = u0.b.D == 9 ? "  " : "Unkown";
        }
        int length = str.length();
        if (length > 30) {
            length = 30;
        }
        int i2 = length * 2;
        int[] iArr = new int[i2 + 4];
        iArr[0] = 227;
        iArr[1] = b2;
        iArr[2] = i2 + 1;
        iArr[3] = 16;
        for (int i3 = 0; i3 < length; i3++) {
            int iCodePointAt = str.codePointAt(i3);
            int i4 = i3 << 1;
            iArr[i4 + 4] = iCodePointAt & 255;
            iArr[i4 + 5] = (iCodePointAt >> 8) & 255;
        }
        z.k.s(iArr);
    }

    public final void m3(int i2, String str) {
        if (str == null) {
            z.k.s(-29, -59, 2, (byte) i2, 1);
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
