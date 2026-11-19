package k0;

import android.app.ActivityManager;
import android.content.Intent;
import android.drm.DrmManagerClient;
import android.net.ProxyProperties;
import android.net.wifi.BatchedScanSettings;
import android.os.SystemProperties;
import android.provider.CalendarContract;
import android.text.format.DateFormat;
import android.text.format.Time;
import app.App;
import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class nn extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8419b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8420c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f8421d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{6, 12}, new int[]{7, 2}, new int[]{8, 13}, new int[]{9, 18}, new int[]{10, 26}, new int[]{18, 29}, new int[]{19, 12}, new int[]{20, 25}, new int[]{21, 6}, new int[]{22, 29}, new int[]{23, -1}, new int[]{24, -1}, new int[]{25, -1}, new int[]{26, -1}, new int[]{27, 0}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8422e = 5;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8423f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f8424g = new j();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f8425h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f8426i = 0.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f8427j = 255;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f8428k = 255;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Runnable f8429l = new k();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Runnable f8430m = new l();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Runnable f8431n = new m();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Runnable f8432o = new n();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f8433p = ProxyProperties.LOCAL_EXCL_LIST;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Runnable f8434q = new o();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f8435r = ProxyProperties.LOCAL_EXCL_LIST;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Runnable f8436s = new p();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Runnable f8437t = new q();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Runnable f8438u = new a();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Runnable f8439v = new b();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Runnable f8440w = new c();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Runnable f8441x = new d();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f8442y = -1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Runnable f8443z = new e();
    public Runnable A = new f();
    public int B = 0;
    public Runnable C = new g();
    public Runnable D = new h();
    public int E = 0;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = u0.b.D;
            if (i2 == 9 || i2 == 3 || i2 == 4 || i2 == 8 || i2 == 10) {
                nn.this.j3((byte) 112, u0.b.l3);
            } else {
                u0.b.l3 = ProxyProperties.LOCAL_EXCL_LIST;
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = u0.b.D;
            if (i2 == 9) {
                nn.this.j3((byte) 113, ProxyProperties.LOCAL_EXCL_LIST);
            } else if (i2 == 3 || i2 == 4 || i2 == 8 || i2 == 10) {
                nn.this.j3((byte) 113, u0.b.m3);
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.D == 1) {
                String str = w0.d.H;
                if (str == null) {
                    nn.this.j3((byte) 112, "----");
                } else {
                    nn.this.j3((byte) 112, str);
                }
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            boolean zIs24HourFormat = DateFormat.is24HourFormat(App.c());
            byte b2 = (byte) (time.year + DrmManagerClient.ERROR_UNKNOWN);
            byte b3 = (byte) (time.month + 1);
            byte b4 = (byte) time.monthDay;
            byte b5 = (byte) time.hour;
            byte b6 = (byte) time.minute;
            byte b7 = (byte) time.second;
            int i2 = time.weekDay;
            if (((byte) i2) == 0) {
                z.k.s(227, -57, 7, b2, b3, b4, ((zIs24HourFormat ? 1 : 0) << 7) | b5, b6, b7, 7);
            } else {
                z.k.s(227, -57, 7, b2, b3, b4, ((zIs24HourFormat ? 1 : 0) << 7) | b5, b6, b7, (byte) i2);
            }
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            nn nnVar = nn.this;
            int i2 = nnVar.f8442y;
            int i3 = u0.b.D;
            if (i2 != i3) {
                nnVar.f8442y = i3;
                if (i3 == 13) {
                    z.k.s(227, -123, 1, 0);
                } else {
                    z.k.s(227, -123, 1, 1);
                }
            }
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            nn nnVar = nn.this;
            int i2 = nnVar.f8422e;
            if (i2 > 0) {
                nnVar.f8422e = i2 - 1;
            }
            if (nnVar.f8422e == 0) {
                st.z0(148, 0);
            }
            l0.c0.m();
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(nn.this.D);
            nn.this.B = 5;
        }
    }

    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            nn nnVar = nn.this;
            int i2 = nnVar.B - 1;
            nnVar.B = i2;
            if (i2 > 0) {
                z.k.s(227, 129, 1, u0.b.f17301a0);
            } else {
                l0.b0.p0(nnVar.D);
                nn.this.B = 5;
            }
        }
    }

    public class i implements o1.p {
        public i() {
        }

        @Override // o1.p
        public void d(Object obj) {
            nn nnVar = nn.this;
            int i2 = nnVar.f8425h;
            int i3 = y0.f.T0;
            if (i2 != i3) {
                nnVar.f8425h = i3;
                if (u0.b.D == 11) {
                    int i4 = y0.f.Q0 == 1 ? 1 : 0;
                    z.k.s(227, 208, 1, y0.f.T0 == 1 ? i4 | 2 : i4 & i.a.Theme_dialogTitleDecorLayout);
                }
            }
        }
    }

    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            nn nnVar = nn.this;
            int i2 = nnVar.f8423f;
            int i3 = y0.f.Q0;
            if (i2 != i3) {
                nnVar.f8423f = i3;
                if (u0.b.D == 11) {
                    int i4 = y0.f.Q0 == 1 ? 1 : 0;
                    z.k.s(227, 208, 1, y0.f.T0 == 1 ? i4 | 2 : i4 & i.a.Theme_dialogTitleDecorLayout);
                }
            }
        }
    }

    public class k implements Runnable {
        public k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            nn.this.f8426i = u0.b.f17354s0;
            if (nn.this.f8426i > 360.0f) {
                nn.c3(nn.this, 360.0f);
            }
            if (nn.this.f8426i < 0.0f) {
                nn.c3(nn.this, 360.0f);
                nn nnVar = nn.this;
                nnVar.f8426i = 360.0f - Math.abs(nnVar.f8426i);
            }
            if ((nn.this.f8426i <= 22.5d && nn.this.f8426i >= 0.0f) || (nn.this.f8426i >= 337.5d && nn.this.f8426i <= 360.0f)) {
                nn.this.f8428k = 0;
            } else if (nn.this.f8426i > 22.5d && nn.this.f8426i < 67.5d) {
                nn.this.f8428k = 8;
            } else if (nn.this.f8426i >= 67.5d && nn.this.f8426i <= 112.5d) {
                nn.this.f8428k = 16;
            } else if (nn.this.f8426i > 112.5d && nn.this.f8426i < 157.5d) {
                nn.this.f8428k = 24;
            } else if (nn.this.f8426i >= 157.5d && nn.this.f8426i <= 202.5d) {
                nn.this.f8428k = 32;
            } else if (nn.this.f8426i > 202.5d && nn.this.f8426i < 247.5d) {
                nn.this.f8428k = 40;
            } else if (nn.this.f8426i >= 247.5d && nn.this.f8426i <= 292.5d) {
                nn.this.f8428k = 48;
            } else if (nn.this.f8426i <= 292.5d || nn.this.f8426i >= 337.5d) {
                nn.this.f8428k = 64;
            } else {
                nn.this.f8428k = 56;
            }
            if (nn.this.f8428k != nn.this.f8427j) {
                z.k.s(227, -55, 2, nn.this.f8428k, 0);
                st.z0(129, u0.b.f17354s0);
                nn nnVar2 = nn.this;
                nnVar2.f8427j = nnVar2.f8428k;
            }
        }
    }

    public class l implements Runnable {
        public l() {
        }

        @Override // java.lang.Runnable
        public void run() {
            st.z0(126, u0.b.f17356t0);
        }
    }

    public class m implements Runnable {
        public m() {
        }

        @Override // java.lang.Runnable
        public void run() {
            st.z0(127, (int) (u0.b.e2 * 10000.0d));
        }
    }

    public class n implements Runnable {
        public n() {
        }

        @Override // java.lang.Runnable
        public void run() {
            st.z0(128, (int) (u0.b.f2 * 10000.0d));
        }
    }

    public class o implements Runnable {
        public o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z2;
            if (!nn.this.f8433p.equals(h0.c.f2498h)) {
                nn nnVar = nn.this;
                String str = h0.c.f2498h;
                nnVar.f8433p = str;
                if (str == null) {
                    nnVar.f8433p = ProxyProperties.LOCAL_EXCL_LIST;
                } else {
                    z2 = str.isEmpty() ? false : true;
                }
            }
            if (u0.b.D == 2) {
                if (z2) {
                    nn nnVar2 = nn.this;
                    nnVar2.j3((byte) 112, nnVar2.f8433p);
                    return;
                }
                String str2 = nn.this.f8433p;
                if (str2 == null || str2.isEmpty()) {
                    nn.this.j3((byte) 112, " ");
                }
            }
        }
    }

    public class p implements Runnable {
        public p() {
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z2;
            if (!nn.this.f8435r.equals(h0.c.f2502j)) {
                nn nnVar = nn.this;
                String str = h0.c.f2502j;
                nnVar.f8435r = str;
                if (str == null) {
                    nnVar.f8435r = ProxyProperties.LOCAL_EXCL_LIST;
                } else {
                    z2 = str.isEmpty() ? false : true;
                }
            }
            if (u0.b.D == 2) {
                if (z2) {
                    nn.this.j3((byte) 113, h0.c.f2502j);
                    return;
                }
                String str2 = h0.c.f2502j;
                if (str2 == null || str2.isEmpty()) {
                    nn.this.j3((byte) 113, ProxyProperties.LOCAL_EXCL_LIST);
                }
            }
        }
    }

    public class q implements Runnable {
        public q() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2;
            int i3 = h0.c.E;
            if (i3 == 3) {
                i2 = 3;
            } else if (i3 != 4) {
                i2 = i3 != 5 ? 0 : 2;
            } else {
                i2 = 1;
            }
            int i4 = h0.c.P / 1000;
            z.k.s(227, 197, 3, i2, (i4 % BatchedScanSettings.MAX_INTERVAL_SEC) / 60, i4 % 60);
        }
    }

    public static /* synthetic */ float c3(nn nnVar, float f2) {
        float f3 = nnVar.f8426i % f2;
        nnVar.f8426i = f3;
        return f3;
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void N2() {
        int i2 = pt.f9191a;
        if (i2 == 721349 || i2 == 5702085) {
            y0.f.C0 = 30;
        }
    }

    @Override // k0.nt
    public void S2() {
        u0.c.f17381m.a(this.C, 1);
        st.A(this.A);
        w0.e.f17810a.a(this.A, 1);
        w0.e.f17814e.a(this.A, 1);
        o1.y yVar = u0.c.f17369a;
        yVar.a(this.A, 1);
        yVar.a(this.f8443z, 1);
        st.A(this.f8441x);
        u0.c.f17383o.a(this.f8438u, 1);
        u0.c.f17384p.a(this.f8439v, 1);
        yVar.a(this.f8439v, 1);
        w0.e.f17812c.a(this.f8440w, 1);
        h0.d.f2523a.a(this.f8437t, 1);
        h0.d.f2534l.a(this.f8436s, 1);
        h0.d.f2525c.a(this.f8434q, 1);
        h0.d.f2526d.a(this.f8437t, 1);
        o1.h.f16860a.a(this.f8429l, 1);
        o1.h.f16862c.a(this.f8430m, 1);
        o1.h.f16863d.a(this.f8431n, 1);
        o1.h.f16864e.a(this.f8432o, 1);
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 1;
        otVar.f8833j = 0;
        otVar.f8838o = 0;
        int i2 = pt.f9191a;
        if (i2 != 721349 && i2 != 5702085) {
            otVar.f8825b = 0;
            return;
        }
        otVar.f8825b = 1;
        if (a.f.v() != null) {
            a.f.v().a(true);
        }
        y0.g.f18105t.a(this.f8424g, 1);
        y0.g.f18096k.a(new i());
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
        }
        if (b2 == 64) {
            int i4 = i2 + 2;
            if (bArr[i4] == 0) {
                st.z0(113, bArr[i2 + 3] & 255);
                return;
            } else {
                if (bArr[i4] == 1) {
                    st.z0(114, bArr[i2 + 3] & 255);
                    return;
                }
                return;
            }
        }
        if (b2 == 77) {
            st.z0(111, ((bArr[i2 + 2] << 8) & 65280) | (bArr[i2 + 3] & 255));
            st.z0(112, (bArr[i2 + 5] & 255) | ((bArr[i2 + 4] << 8) & 65280));
            return;
        }
        if (b2 == 93) {
            int i5 = i2 + 2;
            st.z0(110, (bArr[i5] >> 0) & 1);
            st.z0(130, (bArr[i5] >> 1) & 1);
            return;
        }
        if (b2 == 95) {
            int i6 = i2 + 2;
            st.z0(98, (bArr[i6] >> 7) & 1);
            st.z0(99, (bArr[i6] >> 6) & 1);
            st.z0(100, (bArr[i6] >> 5) & 1);
            st.z0(101, (bArr[i6] >> 4) & 1);
            st.z0(102, (bArr[i6] >> 3) & 1);
            st.z0(103, (bArr[i6] >> 2) & 1);
            st.z0(104, (bArr[i6] >> 1) & 1);
            st.z0(105, (bArr[i6] >> 0) & 1);
            st.z0(106, bArr[i2 + 3] & 255);
            st.z0(107, bArr[i2 + 4] & 255);
            st.z0(108, bArr[i2 + 5] & 255);
            st.z0(109, bArr[i2 + 6] & 255);
            return;
        }
        switch (b2) {
            case 23:
                int i7 = i2 + 2;
                st.z0(116, (bArr[i7] >> 0) & 1);
                st.z0(117, bArr[i2 + 3] & 255);
                st.z0(118, bArr[i2 + 4] & 255);
                st.z0(119, bArr[i2 + 5] & 255);
                st.z0(120, bArr[i2 + 6] & 255);
                st.z0(121, bArr[i2 + 7] & 255);
                st.z0(122, bArr[i2 + 8] & 255);
                int i8 = i2 + 9;
                st.z0(123, 255 & bArr[i8]);
                st.z0(124, (bArr[i8] >> 6) & 1);
                st.z0(125, (bArr[i8] >> 0) & 15);
                if ((bArr[i8] & 128) != 0 && (bArr[i7] & 1) == 0) {
                    z.k.s(227, 132, 2, 1, 1);
                    break;
                }
                break;
            case 24:
                st.z0(131, bArr[i2 + 2] & 255);
                break;
            case 25:
                int i9 = i2 + 2;
                st.z0(132, bArr[i9] & 255);
                if (bArr[i9] == 1) {
                    k3();
                }
                break;
            case 26:
                st.y0(133, new String(bArr, i2 + 2, 16, Charset.forName("ascii")));
                break;
            case 27:
                int i10 = i2 + 2;
                st.z0(134, (bArr[i10] >> 7) & 1);
                st.z0(135, (bArr[i10] >> 6) & 1);
                st.z0(136, (bArr[i10] >> 5) & 1);
                st.z0(137, (bArr[i10] >> 4) & 1);
                st.z0(138, (bArr[i10] >> 3) & 1);
                st.z0(139, (bArr[i10] >> 2) & 1);
                int i11 = i2 + 3;
                st.z0(140, (bArr[i11] >> 7) & 1);
                st.z0(141, (bArr[i11] >> 6) & 1);
                st.z0(142, (bArr[i11] >> 5) & 1);
                st.z0(143, (bArr[i11] >> 4) & 1);
                st.z0(144, (bArr[i11] >> 3) & 1);
                st.z0(145, (bArr[i11] >> 2) & 1);
                break;
            case 28:
                st.y0(146, new String(bArr, i2 + 2, 24, Charset.forName("ascii")));
                break;
            case 29:
                st.y0(147, new String(bArr, i2 + 2, 24, Charset.forName("ascii")));
                break;
            case 30:
                this.f8422e = 6;
                st.z0(148, bArr[i2 + 2] & 255);
                break;
            default:
                switch (b2) {
                    case 32:
                        byte b3 = bArr[i2 + 2];
                        byte b4 = bArr[i2 + 3];
                        this.f8420c = b3 & 255;
                        int i12 = 0;
                        while (true) {
                            iArr = this.f8421d;
                            if (i12 < iArr.length) {
                                int i13 = this.f8420c;
                                if (i13 != iArr[i12][0]) {
                                    i12++;
                                } else if (i13 != 0) {
                                    this.f8419b = i12;
                                }
                            }
                        }
                        switch (this.f8420c) {
                            case 23:
                                for (int i14 = 0; i14 < (b4 & 255); i14++) {
                                    l0.b0.l0(7, 0);
                                }
                                l0.b0.l0(7, 1);
                                break;
                            case 24:
                                for (int i15 = 0; i15 < (b4 & 255); i15++) {
                                    l0.b0.l0(8, 0);
                                }
                                l0.b0.l0(8, 1);
                                break;
                            case 25:
                                for (int i16 = 0; i16 < (b4 & 255); i16++) {
                                    l0.b0.l0(31, 0);
                                }
                                l0.b0.l0(31, 1);
                                break;
                            case 26:
                                for (int i17 = 0; i17 < (b4 & 255); i17++) {
                                    l0.b0.l0(30, 0);
                                }
                                l0.b0.l0(30, 1);
                                break;
                            default:
                                int i18 = b4 & 255;
                                if (i18 == 1) {
                                    if (i12 < iArr.length) {
                                        l0.b0.l0(iArr[i12][1], 0);
                                    }
                                } else if (i18 == 0) {
                                    int i19 = this.f8419b;
                                    if (i19 < iArr.length && i19 != 255) {
                                        l0.b0.l0(iArr[i19][1], 1);
                                    }
                                    this.f8419b = 255;
                                }
                                break;
                        }
                        break;
                    case 33:
                        int i20 = i2 + 2;
                        st.z0(10, (bArr[i20] >> 7) & 1);
                        st.z0(11, (bArr[i20] >> 6) & 1);
                        st.z0(12, (bArr[i20] >> 5) & 1);
                        st.z0(13, (bArr[i20] >> 3) & 1);
                        st.z0(62, (bArr[i20] >> 2) & 1);
                        int i21 = i2 + 3;
                        st.z0(18, (bArr[i21] >> 7) & 1);
                        st.z0(19, (bArr[i21] >> 6) & 1);
                        st.z0(20, (bArr[i21] >> 5) & 1);
                        st.z0(21, (bArr[i21] >> 0) & 15);
                        int i22 = i2 + 6;
                        st.z0(37, (bArr[i22] >> 0) & 1);
                        int i23 = i2 + 4;
                        int i24 = bArr[i23] & 255;
                        if (i24 == 0) {
                            st.z0(27, -2);
                        } else if (i24 == 255) {
                            st.z0(27, -3);
                        } else {
                            st.z0(27, bArr[i23] & 255);
                        }
                        int i25 = i2 + 5;
                        int i26 = bArr[i25] & 255;
                        if (i26 == 0) {
                            st.z0(28, -2);
                        } else if (i26 == 255) {
                            st.z0(28, -3);
                        } else {
                            st.z0(28, bArr[i25] & 255);
                        }
                        st.z0(53, (bArr[i22] >> 3) & 1);
                        st.z0(65, (bArr[i22] >> 7) & 1);
                        st.z0(16, (bArr[i22] >> 6) & 1);
                        int i27 = i2 + 7;
                        st.z0(29, (bArr[i27] >> 4) & 7);
                        st.z0(30, (bArr[i27] >> 0) & 7);
                        int i28 = i2 + 9;
                        st.z0(66, (bArr[i28] >> 7) & 1);
                        st.z0(31, (bArr[i28] >> 4) & 7);
                        st.z0(32, (bArr[i28] >> 0) & 7);
                        break;
                    case 34:
                        u0.d.R2(l0.c0.f1(bArr[i2 + 2] & 255));
                        u0.d.S2(l0.c0.f1(bArr[i2 + 3] & 255));
                        u0.d.T2(l0.c0.f1(bArr[i2 + 4] & 255));
                        u0.d.U2(l0.c0.f1(bArr[i2 + 5] & 255));
                        break;
                    case 35:
                        int i29 = i2 + 2;
                        int i30 = bArr[i29] & 255;
                        int i31 = i2 + 3;
                        int i32 = bArr[i31] & 255;
                        int i33 = i2 + 4;
                        int i34 = bArr[i33] & 255;
                        int i35 = i2 + 5;
                        int i36 = bArr[i35] & 255;
                        if (i30 == 0 && i32 == 0 && i34 == 0 && i36 == 0) {
                            u0.d.C2(0);
                        } else if ((l0.c0.f13057g != i30 || l0.c0.f13058h != i32 || l0.c0.f13059i != i34 || l0.c0.f13060j != i36) && u0.b.f17342o == 0) {
                            u0.d.C2(1);
                            l0.c0.f13061k = 4;
                            l0.b0.b(l0.c0.f13062l);
                        }
                        l0.c0.f13057g = i30;
                        l0.c0.f13058h = i32;
                        l0.c0.f13059i = i34;
                        l0.c0.f13060j = i36;
                        u0.d.D2(l0.c0.f1(bArr[i29] & 255));
                        u0.d.E2(l0.c0.f1(bArr[i31] & 255));
                        u0.d.F2(l0.c0.f1(bArr[i33] & 255));
                        u0.d.G2(l0.c0.f1(bArr[i35] & 255));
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
                        st.z0(0, (b5 >> 2) & 1);
                        break;
                    default:
                        switch (b2) {
                            case 39:
                                int i37 = bArr[i2 + 2] & 255;
                                if (i37 == 0) {
                                    u0.d.A3(0);
                                } else {
                                    u0.d.B3(bArr[i2 + 3] == 1 ? (268435456 | ((i37 * 10) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR)) & (-1) : (i37 * 5) + 605);
                                }
                                break;
                            case 40:
                                int i38 = bArr[i2 + 2] & 255;
                                int i39 = bArr[i2 + 3] & 255;
                                int i40 = bArr[i2 + 4] & 255;
                                int i41 = bArr[i2 + 5] & 255;
                                st.z0(1031, i38 | (i39 << 8));
                                st.z0(1032, (i41 << 8) | i40);
                                break;
                            case 41:
                                st.i(bArr[i2 + 2], bArr[i2 + 3], true, 4600);
                                break;
                        }
                        break;
                }
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.C);
        l0.b0.p0(this.D);
        st.r0(this.A);
        w0.e.f17810a.d(this.A);
        w0.e.f17814e.d(this.A);
        o1.y yVar = u0.c.f17369a;
        yVar.d(this.A);
        st.r0(this.f8441x);
        yVar.d(this.f8439v);
        yVar.d(this.f8443z);
        u0.c.f17383o.d(this.f8438u);
        u0.c.f17384p.d(this.f8439v);
        w0.e.f17812c.d(this.f8440w);
        o1.h.f16860a.d(this.f8429l);
        o1.h.f16862c.d(this.f8430m);
        o1.h.f16863d.d(this.f8431n);
        o1.h.f16864e.d(this.f8432o);
        int i2 = pt.f9191a;
        if (i2 == 721349 || i2 == 5702085) {
            if (a.f.v() != null) {
                a.f.v().a(false);
            }
            y0.g.f18105t.d(this.f8424g);
        }
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 149) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            z.k.s(227, 130, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 1) {
            z.k.s(227, 198, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 2) {
            z.k.s(227, 134, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 9) {
            if (T2(iArr, 2)) {
                z.k.s(227, -33, 2, iArr[0], iArr[1]);
            }
        } else {
            if (i2 != 10) {
                if (i2 != 13) {
                    return;
                }
                z.k.s(227, -124, 2, iArr[0], iArr[1]);
                return;
            }
            z.k.s(227, -35, 2, iArr[0], iArr[1]);
            if (iArr[0] == 2) {
                int i3 = this.E + 1;
                this.E = i3;
                st.z0(115, i3);
                if (this.E > 2) {
                    this.E = 0;
                }
            }
        }
    }

    public String i3() {
        List<ActivityManager.RunningTaskInfo> runningTasks = a.f.d().getRunningTasks(2);
        if (runningTasks == null || runningTasks.size() <= 0) {
            return null;
        }
        try {
            return runningTasks.get(0).topActivity.getClassName();
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public final void j3(byte b2, String str) {
        if (str == null) {
            str = "  ";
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

    public final void k3() {
        if (i3().equals("com.syu.carinfo.xp.ziyouguang.PAFordCarSyncActi")) {
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.syu.canbus", "com.syu.carinfo.xp.ziyouguang.PAFordCarSyncActi");
        intent.addCategory(Intent.CATEGORY_DEFAULT);
        intent.setFlags(268435456);
        App.c().startActivity(intent);
    }
}
