package k0;

import android.content.Intent;
import android.drm.DrmManagerClient;
import android.media.videoeditor.MediaProperties;
import android.net.dhcp.DhcpPacket;
import android.net.wifi.BatchedScanSettings;
import android.os.SystemProperties;
import android.provider.CalendarContract;
import android.text.Spanned;
import android.text.format.Time;
import app.App;
import util.log.LogType;

/* JADX INFO: loaded from: classes2.dex */
public class sl extends nt implements o1.q {
    public static int B;
    public static int C;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10265b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10268e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10266c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f10267d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{8, 13}, new int[]{9, 18}, new int[]{10, 26}, new int[]{19, 3}, new int[]{20, 4}, new int[]{21, 6}, new int[]{22, 29}, new int[]{23, 12}, new int[]{24, 53}, new int[]{136, 2}};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10269f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[][] f10270g = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 3}, new int[]{4, 4}, new int[]{5, 9}, new int[]{6, 13}, new int[]{7, 2}, new int[]{8, 6}, new int[]{9, 26}, new int[]{10, 55}, new int[]{11, 18}, new int[]{12, 54}, new int[]{13, 58}, new int[]{14, 1}, new int[]{15, 5}, new int[]{16, 53}, new int[]{17, 15}, new int[]{18, 24}, new int[]{19, 38}, new int[]{20, 25}, new int[]{21, 11}, new int[]{22, 62}, new int[]{23, 29}, new int[]{24, 0}, new int[]{25, 34}, new int[]{26, 35}, new int[]{27, 32}, new int[]{28, 33}, new int[]{29, -1}, new int[]{30, 62}, new int[]{31, -1}, new int[]{132, 34}, new int[]{133, 35}, new int[]{134, 32}, new int[]{135, 33}};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final byte[] f10271h = new byte[1024];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10272i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f10273j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f10274k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f10275l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Runnable f10276m = new a();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public o1.g0 f10277n = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f10278o = 1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f10279p = 2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Runnable f10280q = new b();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Runnable f10281r = new c();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Runnable f10282s = new d();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Runnable f10283t = new e();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f10284u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Runnable f10285v = new f();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f10286w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Runnable f10287x = new g();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Runnable f10288y = new h();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int[] f10289z = {34, 204};
    public int A = 0;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            z.k.s(227, 135, 6, time.year + DrmManagerClient.ERROR_UNKNOWN, time.month + 1, time.monthDay, time.hour, time.minute, time.second);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            sl.this.j3((byte) 112, u0.b.l3);
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            sl.this.j3((byte) 114, u0.b.n3);
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            sl.this.j3((byte) 113, u0.b.m3);
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            sl.this.a3();
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = pt.W == 1 ? 1 : 0;
            switch (pt.f9191a) {
                case 590279:
                    z.k.s(227, 226, 2, 208, i2);
                    break;
                case 655815:
                    z.k.s(227, 226, 2, 209, i2);
                    break;
                case 1966534:
                case 6357445:
                    z.k.s(227, 226, 2, 0, i2);
                    break;
                case 2032070:
                case 6422981:
                    z.k.s(227, 226, 2, 1, i2);
                    break;
                case 2097606:
                case 6488517:
                    z.k.s(227, 226, 2, 16, i2);
                    break;
                case 2163142:
                case 6554053:
                    z.k.s(227, 226, 2, 17, i2);
                    break;
                case 2228678:
                case 6619589:
                    z.k.s(227, 226, 2, 32, i2);
                    break;
                case 2294214:
                case 6685125:
                    z.k.s(227, 226, 2, 33, i2);
                    break;
                case 2359750:
                case 6750661:
                    z.k.s(227, 226, 2, 48, i2);
                    break;
                case 2425286:
                case 6816197:
                    z.k.s(227, 226, 2, 49, i2);
                    break;
                case 3736008:
                case 13697480:
                    z.k.s(227, 226, 2, 179, i2);
                    break;
                case 3801544:
                case 13763016:
                    z.k.s(227, 226, 2, 180, i2);
                    break;
                case 6881733:
                    z.k.s(227, 226, 2, 144, i2);
                    break;
                case 6947269:
                    z.k.s(227, 226, 2, 145, i2);
                    break;
                case 7012805:
                    z.k.s(227, 226, 2, 146, i2);
                    break;
                case 7078341:
                    z.k.s(227, 226, 2, 147, i2);
                    break;
                case 7143877:
                    z.k.s(227, 226, 2, 160, i2);
                    break;
                case 7209413:
                    z.k.s(227, 226, 2, 161, i2);
                    break;
                case 7274949:
                    z.k.s(227, 226, 2, 162, i2);
                    break;
                case 7340485:
                    z.k.s(227, 226, 2, 163, i2);
                    break;
                case 7406021:
                    z.k.s(227, 226, 2, 164, i2);
                    break;
                case 7471557:
                    z.k.s(227, 226, 2, 165, i2);
                    break;
                case 7537093:
                    z.k.s(227, 226, 2, 166, i2);
                    break;
                case 7602629:
                    z.k.s(227, 226, 2, 176, i2);
                    break;
                case 7668165:
                    z.k.s(227, 226, 2, 177, i2);
                    break;
                case 7733701:
                    z.k.s(227, 226, 2, 178, i2);
                    break;
                case 7799237:
                    z.k.s(227, 226, 2, 179, i2);
                    break;
                case 7864773:
                    z.k.s(227, 226, 2, 180, i2);
                    break;
            }
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(sl.this.f10288y);
            sl.this.f10286w = 5;
        }
    }

    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            sl slVar = sl.this;
            int i2 = slVar.f10286w - 1;
            slVar.f10286w = i2;
            if (i2 <= 0) {
                l0.b0.p0(slVar.f10288y);
                sl.this.f10286w = 6;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            if (u0.b.f17301a0 == 1) {
                z.k.s(227, 144, 2, 50, 0);
                sl slVar2 = sl.this;
                slVar2.c3(slVar2.f10277n.b(1, 0));
                sl slVar3 = sl.this;
                slVar3.d3(slVar3.f10277n.b(2, 0));
                int i3 = pt.W == 1 ? 1 : 0;
                switch (pt.f9191a) {
                    case 1966534:
                    case 2032070:
                    case 2097606:
                    case 2163142:
                    case 2228678:
                    case 2294214:
                    case 2359750:
                    case 2425286:
                    case 6357445:
                    case 6422981:
                    case 6488517:
                    case 6554053:
                    case 6619589:
                    case 6685125:
                    case 6750661:
                    case 6816197:
                        z.k.s(227, 132, 2, 8, 1);
                        break;
                }
                switch (pt.f9191a) {
                    case 590279:
                        z.k.s(227, 226, 2, 208, i3);
                        break;
                    case 655815:
                        z.k.s(227, 226, 2, 209, i3);
                        break;
                    case 1966534:
                    case 6357445:
                        z.k.s(227, 226, 2, 0, i3);
                        break;
                    case 2032070:
                    case 6422981:
                        z.k.s(227, 226, 2, 1, i3);
                        break;
                    case 2097606:
                    case 6488517:
                        z.k.s(227, 226, 2, 16, i3);
                        break;
                    case 2163142:
                    case 6554053:
                        z.k.s(227, 226, 2, 17, i3);
                        break;
                    case 2228678:
                    case 6619589:
                        z.k.s(227, 226, 2, 32, i3);
                        break;
                    case 2294214:
                    case 6685125:
                        z.k.s(227, 226, 2, 33, i3);
                        break;
                    case 2359750:
                    case 6750661:
                        z.k.s(227, 226, 2, 48, i3);
                        break;
                    case 2425286:
                    case 6816197:
                        z.k.s(227, 226, 2, 49, i3);
                        break;
                    case 3736008:
                    case 13697480:
                        z.k.s(227, 226, 2, 179, i3);
                        break;
                    case 3801544:
                    case 13763016:
                        z.k.s(227, 226, 2, 180, i3);
                        break;
                    case 6881733:
                        z.k.s(227, 226, 2, 144, i3);
                        break;
                    case 6947269:
                        z.k.s(227, 226, 2, 145, i3);
                        break;
                    case 7012805:
                        z.k.s(227, 226, 2, 146, i3);
                        break;
                    case 7078341:
                        z.k.s(227, 226, 2, 147, i3);
                        break;
                    case 7143877:
                        z.k.s(227, 226, 2, 160, i3);
                        break;
                    case 7209413:
                        z.k.s(227, 226, 2, 161, i3);
                        break;
                    case 7274949:
                        z.k.s(227, 226, 2, 162, i3);
                        break;
                    case 7340485:
                        z.k.s(227, 226, 2, 163, i3);
                        break;
                    case 7406021:
                        z.k.s(227, 226, 2, 164, i3);
                        break;
                    case 7471557:
                        z.k.s(227, 226, 2, 165, i3);
                        break;
                    case 7537093:
                        z.k.s(227, 226, 2, 166, i3);
                        break;
                    case 7602629:
                        z.k.s(227, 226, 2, 176, i3);
                        break;
                    case 7668165:
                        z.k.s(227, 226, 2, 177, i3);
                        break;
                    case 7733701:
                        z.k.s(227, 226, 2, 178, i3);
                        break;
                    case 7799237:
                        z.k.s(227, 226, 2, 179, i3);
                        break;
                    case 7864773:
                        z.k.s(227, 226, 2, 180, i3);
                        break;
                }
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
        this.f10277n.a();
        u0.c.f17381m.a(this.f10287x, 1);
        qt.f9701b.a(this.f10285v, 1);
        st.A(this.f10276m);
        switch (pt.f9191a) {
            case 1966534:
            case 2032070:
            case 2097606:
            case 2163142:
            case 2228678:
            case 2294214:
            case 2359750:
            case 2425286:
            case 3736008:
            case 3801544:
            case 6357445:
            case 6422981:
            case 6488517:
            case 6554053:
            case 6619589:
            case 6685125:
            case 6750661:
            case 6816197:
            case 6881733:
            case 6947269:
            case 7012805:
            case 7078341:
            case 7143877:
            case 7209413:
            case 7274949:
            case 7340485:
            case 7406021:
            case 7471557:
            case 7537093:
            case 7602629:
            case 7668165:
            case 7733701:
            case 7799237:
            case 7864773:
            case 13697480:
            case 13763016:
                this.f8513a.f8832i = 1;
                break;
            case 14221764:
                break;
            default:
                st.A(this.f10283t);
                w0.e.f17810a.a(this.f10283t, 1);
                w0.e.f17814e.a(this.f10283t, 1);
                u0.c.f17369a.a(this.f10283t, 1);
                u0.c.f17383o.a(this.f10280q, 1);
                u0.c.f17385q.a(this.f10281r, 1);
                u0.c.f17384p.a(this.f10282s, 1);
                break;
        }
        if (App.c().getResources().getConfiguration().orientation == 1) {
            if (a.f.w() >= 1080) {
                this.f8513a.f8832i = 1;
                return;
            }
            return;
        }
        if (a.f.w() >= 1920) {
            this.f8513a.f8832i = 1;
        }
        int i2 = pt.f9191a;
        if (i2 == 590279 || i2 == 655815) {
            this.f8513a.f8832i = 0;
        }
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int[][] iArr2;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        byte b2 = bArr[i2];
        if (b2 == 29) {
            int i11 = i2 + 2;
            int i12 = bArr[i11] & 255;
            int i13 = i2 + 3;
            int i14 = bArr[i13] & 255;
            int i15 = i2 + 4;
            int i16 = bArr[i15] & 255;
            int i17 = i2 + 5;
            int i18 = bArr[i17] & 255;
            if (i12 == 0 && i14 == 0 && i16 == 0 && i18 == 0) {
                u0.d.C2(0);
            } else if ((l0.c0.f13057g != i12 || l0.c0.f13058h != i14 || l0.c0.f13059i != i16 || l0.c0.f13060j != i18) && u0.b.f17342o == 0) {
                u0.d.C2(1);
                l0.c0.f13061k = 4;
                l0.b0.b(l0.c0.f13062l);
            }
            l0.c0.f13057g = i12;
            l0.c0.f13058h = i14;
            l0.c0.f13059i = i16;
            l0.c0.f13060j = i18;
            u0.d.D2(l0.c0.T0(bArr[i11] & 255));
            int i19 = pt.f9191a;
            if (i19 == 3736008 || i19 == 3801544 || i19 == 13697480 || i19 == 13763016) {
                u0.d.E2(l0.c0.V0(bArr[i13] & 255));
                u0.d.F2(l0.c0.V0(bArr[i15] & 255));
            } else {
                u0.d.E2(l0.c0.T0(bArr[i13] & 255));
                u0.d.F2(l0.c0.T0(bArr[i15] & 255));
            }
            u0.d.G2(l0.c0.T0(bArr[i17] & 255));
            return;
        }
        if (b2 == 30) {
            u0.d.R2(l0.c0.T0(bArr[i2 + 2] & 255));
            int i20 = pt.f9191a;
            if (i20 == 3736008 || i20 == 3801544 || i20 == 13697480 || i20 == 13763016) {
                u0.d.S2(l0.c0.V0(bArr[i2 + 3] & 255));
                u0.d.T2(l0.c0.V0(bArr[i2 + 4] & 255));
            } else {
                u0.d.S2(l0.c0.T0(bArr[i2 + 3] & 255));
                u0.d.T2(l0.c0.T0(bArr[i2 + 4] & 255));
            }
            u0.d.U2(l0.c0.T0(bArr[i2 + 5] & 255));
            return;
        }
        if (b2 == 32) {
            if (u0.b.f17301a0 == 0) {
                return;
            }
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            this.f10266c = b3 & 255;
            int i21 = 0;
            while (true) {
                iArr = this.f10267d;
                if (i21 >= iArr.length) {
                    break;
                }
                int i22 = this.f10266c;
                if (i22 == iArr[i21][0]) {
                    if (i22 == 0) {
                        break;
                    }
                    this.f10265b = i21;
                    break;
                }
                i21++;
            }
            int i23 = b4 & 255;
            if (i23 == 1) {
                if (i21 < iArr.length) {
                    l0.b0.l0(iArr[i21][1], 0);
                    return;
                }
                return;
            } else {
                if (i23 == 0) {
                    int i24 = this.f10265b;
                    if (i24 < iArr.length && i24 != 255) {
                        l0.b0.l0(iArr[i24][1], 1);
                    }
                    this.f10265b = 255;
                    return;
                }
                return;
            }
        }
        if (b2 == 36) {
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
            st.z0(0, (b5 >> 0) & 1);
            return;
        }
        if (b2 == 38) {
            int i25 = i2 + 2;
            st.z0(98, (bArr[i25] >> 7) & 1);
            st.z0(99, (bArr[i25] >> 4) & 7);
            st.z0(100, (bArr[i25] >> 2) & 3);
            st.z0(101, (bArr[i25] >> 0) & 3);
            int i26 = i2 + 3;
            st.z0(102, (bArr[i26] >> 7) & 1);
            st.z0(103, (bArr[i26] >> 6) & 1);
            st.z0(104, (bArr[i26] >> 5) & 1);
            st.z0(105, (bArr[i26] >> 4) & 1);
            st.z0(106, (bArr[i26] >> 0) & 7);
            int i27 = i2 + 4;
            st.z0(107, (bArr[i27] >> 7) & 1);
            st.z0(108, (bArr[i27] >> 6) & 1);
            st.z0(109, (bArr[i27] >> 5) & 1);
            st.z0(110, (bArr[i27] >> 4) & 1);
            st.z0(111, (bArr[i27] >> 3) & 1);
            st.z0(112, (bArr[i27] >> 0) & 7);
            int i28 = i2 + 5;
            st.z0(113, (bArr[i28] >> 7) & 1);
            st.z0(114, (bArr[i28] >> 6) & 1);
            st.z0(115, (bArr[i28] >> 0) & 3);
            int i29 = i2 + 7;
            st.z0(116, (bArr[i29] >> 4) & 3);
            st.z0(117, (bArr[i29] >> 0) & 15);
            int i30 = i2 + 8;
            st.z0(118, (bArr[i30] >> 5) & 7);
            st.z0(177, (bArr[i30] >> 3) & 3);
            int i31 = i2 + 9;
            st.z0(178, (bArr[i31] >> 5) & 7);
            st.z0(179, (bArr[i31] >> 4) & 1);
            st.z0(180, (bArr[i31] >> 3) & 1);
            st.z0(181, (bArr[i31] >> 2) & 1);
            return;
        }
        if (b2 == 41) {
            st.k(bArr[i2 + 2], bArr[i2 + 3], false, MediaProperties.HEIGHT_360);
            return;
        }
        if (b2 == 52) {
            st.z0(127, (bArr[i2 + 4] & 65280) | ((bArr[i2 + 3] << 8) & 65280) | ((bArr[i2 + 2] << 16) & Spanned.SPAN_PRIORITY));
            return;
        }
        if (b2 == 54) {
            switch (bArr[i2 + 2]) {
                case 0:
                    l0.b0.l0(75, 0);
                    l0.b0.l0(75, 1);
                    break;
                case 1:
                    l0.b0.l0(74, 0);
                    l0.b0.l0(74, 1);
                    break;
                case 2:
                    l0.b0.l0(54, 0);
                    l0.b0.l0(54, 1);
                    break;
                case 3:
                    l0.b0.l0(54, 0);
                    l0.b0.l0(54, 1);
                    break;
                case 4:
                    l0.b0.l0(76, 0);
                    l0.b0.l0(76, 1);
                    break;
                case 5:
                    l0.b0.l0(53, 0);
                    l0.b0.l0(53, 1);
                    break;
                case 6:
                    l0.b0.l0(52, 0);
                    l0.b0.l0(52, 1);
                    break;
            }
            return;
        }
        if (b2 == 64) {
            byte b6 = bArr[i2 + 2];
            byte b7 = bArr[i2 + 3];
            this.f10269f = b6 & 255;
            int i32 = 0;
            while (true) {
                iArr2 = this.f10270g;
                if (i32 >= iArr2.length) {
                    break;
                }
                int i33 = this.f10269f;
                if (i33 == iArr2[i32][0]) {
                    if (i33 == 0) {
                        break;
                    }
                    this.f10268e = i32;
                    break;
                }
                i32++;
            }
            int i34 = this.f10269f;
            if (i34 == 29) {
                if ((b7 & 255) == 1) {
                    if (u0.b.D == 1) {
                        l0.b0.l0(21, 0);
                        l0.b0.l0(21, 1);
                        return;
                    } else {
                        l0.b0.l0(16, 0);
                        l0.b0.l0(16, 1);
                        return;
                    }
                }
                return;
            }
            if (i34 == 31) {
                if ((b7 & 255) == 1) {
                    k3();
                    return;
                }
                return;
            }
            if (i34 != 136) {
                if (i34 != 137) {
                    switch (i34) {
                        case 128:
                            for (int i35 = 0; i35 < (b7 & 255); i35++) {
                                l0.b0.l0(7, 0);
                            }
                            l0.b0.l0(7, 1);
                            break;
                        case 129:
                            for (int i36 = 0; i36 < (b7 & 255); i36++) {
                                l0.b0.l0(8, 0);
                            }
                            l0.b0.l0(8, 1);
                            break;
                        case 130:
                            break;
                        case 131:
                            break;
                        default:
                            int i37 = b7 & 255;
                            if (i37 == 1) {
                                if (i32 < iArr2.length) {
                                    l0.b0.l0(iArr2[i32][1], 0);
                                }
                            } else if (i37 == 0) {
                                int i38 = this.f10268e;
                                if (i38 < iArr2.length && i38 != 255) {
                                    l0.b0.l0(iArr2[i38][1], 1);
                                }
                                this.f10268e = 255;
                            }
                            break;
                    }
                    return;
                }
                for (int i39 = 0; i39 < (b7 & 255); i39++) {
                    l0.b0.l0(30, 0);
                }
                l0.b0.l0(30, 1);
                return;
            }
            for (int i40 = 0; i40 < (b7 & 255); i40++) {
                l0.b0.l0(31, 0);
            }
            l0.b0.l0(31, 1);
            return;
        }
        if (b2 == 110) {
            st.z0(172, ((bArr[i2 + 3] << 8) & 65280) | (bArr[i2 + 2] & 255));
            st.z0(173, ((bArr[i2 + 5] << 8) & 65280) | (bArr[i2 + 4] & 255));
            st.z0(174, ((bArr[i2 + 7] << 8) & 65280) | (bArr[i2 + 6] & 255));
            st.z0(175, ((bArr[i2 + 9] << 8) & 65280) | (bArr[i2 + 8] & 255));
            st.z0(176, (bArr[i2 + 10] & 255) | ((bArr[i2 + 11] << 8) & 65280));
            return;
        }
        if (b2 != 85) {
            if (b2 == 86) {
                int i41 = i2 + 2;
                if ((bArr[i41] & 255) == 16) {
                    st.z0(40, -2);
                } else if ((bArr[i41] & 255) == 80) {
                    st.z0(40, -3);
                } else if ((bArr[i41] & 255) == 0 || (bArr[i41] & 255) == 255) {
                    st.z0(40, -1);
                } else {
                    st.z0(40, bArr[i41] & 255);
                }
                int i42 = i2 + 3;
                if ((bArr[i42] & 255) == 16) {
                    st.z0(41, -2);
                } else if ((bArr[i42] & 255) == 80) {
                    st.z0(41, -3);
                } else if ((bArr[i42] & 255) == 0 || (bArr[i42] & 255) == 255) {
                    st.z0(41, -1);
                } else {
                    st.z0(41, bArr[i42] & 255);
                }
                int i43 = i2 + 4;
                st.z0(44, bArr[i43] & DhcpPacket.DHCP_DOMAIN_NAME);
                int i44 = (bArr[i43] >> 4) & 15;
                if (i44 != 1) {
                    if (i44 == 2) {
                        i10 = 1;
                    } else if (i44 != 3) {
                        i10 = 0;
                    } else {
                        i10 = 0;
                        i9 = 1;
                    }
                    i9 = i10;
                } else {
                    i9 = 0;
                    i10 = 1;
                }
                st.z0(46, i10);
                st.z0(47, i9);
                st.z0(43, (bArr[i2 + 6] >> 0) & 1);
                return;
            }
            if (b2 == 97) {
                int i45 = i2 + 2;
                st.z0(131, (bArr[i45] >> 0) & 1);
                st.z0(132, (bArr[i45] >> 1) & 1);
                st.z0(133, (bArr[i45] >> 2) & 1);
                st.z0(134, (bArr[i45] >> 3) & 1);
                st.z0(135, (bArr[i45] >> 4) & 1);
                st.z0(136, (bArr[i45] >> 5) & 1);
                st.z0(137, (bArr[i2 + 3] >> 4) & 15);
                st.z0(138, (bArr[i45] >> 7) & 1);
                return;
            }
            if (b2 != 98) {
                switch (b2) {
                    case 48:
                        st.M(new String(bArr, i2 + 2, i3 - 2));
                        break;
                    case 49:
                        int i46 = i2 + 2;
                        st.z0(119, (bArr[i46] >> 4) & 15);
                        st.z0(120, (bArr[i46] >> 0) & 15);
                        int i47 = i2 + 3;
                        st.z0(121, (bArr[i47] >> 4) & 15);
                        st.z0(122, (bArr[i47] >> 0) & 15);
                        int i48 = i2 + 4;
                        st.z0(123, (bArr[i48] >> 4) & 15);
                        st.z0(124, (bArr[i48] >> 0) & 15);
                        st.z0(125, (bArr[i2 + 5] >> 0) & 255);
                        int i49 = i2 + 6;
                        st.z0(126, (bArr[i49] >> 0) & 1);
                        st.z0(168, (bArr[i49] >> 2) & 3);
                        break;
                    case 50:
                        int i50 = i2 + 2;
                        if (((bArr[i50] >> 6) & 1) == 0) {
                            z.k.s(227, 132, 2, 8, 1);
                        }
                        if (((bArr[i50] >> 7) & 1) == 1) {
                            z.k.s(227, 132, 2, 10, 0);
                        }
                        st.z0(128, (bArr[i50] >> 0) & 1);
                        st.z0(169, (bArr[i50] >> 7) & 1);
                        st.z0(170, (bArr[i50] >> 6) & 1);
                        if (((bArr[i50] >> 2) & 1) == 1) {
                            if (((bArr[i50] >> 3) & 1) == 1) {
                                st.a(1);
                            } else {
                                st.a(0);
                            }
                        }
                        break;
                }
                return;
            }
            if (this.f10286w == 6) {
                int i51 = i2 + 2;
                if (bArr[i51] != this.f10284u) {
                    byte b8 = bArr[i51];
                    this.f10284u = b8;
                    if (b8 == 1) {
                        m3();
                    } else if (b8 == 2) {
                        l3();
                    }
                } else if (bArr[i51] == 2 && u0.b.D != 11) {
                    l3();
                } else if (bArr[i51] == 1 && u0.b.D != 11) {
                    m3();
                }
            }
            int i52 = i2 + 2;
            st.z0(139, bArr[i52] & 255);
            int i53 = bArr[i52] & 255;
            if (i53 != 1) {
                if (i53 != 2) {
                    return;
                }
                st.z0(138, (bArr[i2 + 4] >> 0) & 15);
                int i54 = i2 + 5;
                st.z0(157, (bArr[i54] >> 4) & 15);
                st.z0(167, (bArr[i54] >> 1) & 1);
                st.z0(158, (bArr[i54] >> 0) & 1);
                st.z0(159, ((bArr[i2 + 7] << 8) & 65280) | (bArr[i2 + 6] & 255));
                st.z0(160, ((bArr[i2 + 9] << 8) & 65280) | (bArr[i2 + 8] & 255));
                st.z0(163, bArr[i2 + 10] & 255);
                st.z0(162, bArr[i2 + 11] & 255);
                st.z0(161, bArr[i2 + 12] & 255);
                st.z0(166, bArr[i2 + 13] & 255);
                st.z0(165, bArr[i2 + 14] & 255);
                st.z0(164, bArr[i2 + 15] & 255);
                return;
            }
            int i55 = i2 + 3;
            if (bArr[i55] == 0) {
                st.z0(140, bArr[i2 + 4] & 255);
                int i56 = i2 + 5;
                st.z0(143, (bArr[i56] >> 7) & 1);
                st.z0(142, (bArr[i56] >> 5) & 1);
                st.z0(141, (bArr[i56] >> 0) & 15);
                st.z0(144, (bArr[i2 + 6] & 255) | ((bArr[i2 + 7] << 8) & 65280));
                return;
            }
            if (bArr[i55] == 1) {
                st.z0(140, bArr[i2 + 4] & 255);
                st.z0(145, ((bArr[i2 + 6] << 8) & 65280) | (bArr[i2 + 5] & 255));
                st.z0(146, ((bArr[i2 + 8] << 8) & 65280) | (bArr[i2 + 7] & 255));
                st.z0(147, ((bArr[i2 + 10] << 8) & 65280) | (bArr[i2 + 9] & 255));
                st.z0(148, ((bArr[i2 + 12] << 8) & 65280) | (bArr[i2 + 11] & 255));
                st.z0(149, ((bArr[i2 + 14] << 8) & 65280) | (bArr[i2 + 13] & 255));
                st.z0(150, (bArr[i2 + 15] & 255) | ((bArr[i2 + 16] << 8) & 65280));
                return;
            }
            if (bArr[i55] == 2) {
                st.z0(140, bArr[i2 + 4] & 255);
                st.z0(151, ((bArr[i2 + 6] << 8) & 65280) | (bArr[i2 + 5] & 255));
                st.z0(152, ((bArr[i2 + 8] << 8) & 65280) | (bArr[i2 + 7] & 255));
                st.z0(153, ((bArr[i2 + 10] << 8) & 65280) | (bArr[i2 + 9] & 255));
                st.z0(154, ((bArr[i2 + 12] << 8) & 65280) | (bArr[i2 + 11] & 255));
                st.z0(155, ((bArr[i2 + 14] << 8) & 65280) | (bArr[i2 + 13] & 255));
                st.z0(156, (bArr[i2 + 15] & 255) | ((bArr[i2 + 16] << 8) & 65280));
                return;
            }
            return;
        }
        if (u0.b.f17301a0 == 0) {
            return;
        }
        int i57 = i2 + 2;
        int i58 = bArr[i57] & 255;
        int i59 = i2 + 3;
        int i60 = bArr[i59] & 255;
        if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
            i58 = bArr[i59] & 255;
            i60 = bArr[i57] & 255;
        }
        if (i58 == 16) {
            st.z0(27, -2);
        } else if (i58 == 80) {
            st.z0(27, -3);
        } else if (i58 == 0 || i58 == 255) {
            st.z0(27, -1);
        } else {
            st.z0(27, i58 & 127);
        }
        if (i60 == 16) {
            st.z0(28, -2);
        } else if (i60 == 80) {
            st.z0(28, -3);
        } else if (i60 == 0 || i60 == 255) {
            st.z0(28, -1);
        } else {
            st.z0(28, i60 & 127);
        }
        int i61 = i2 + 4;
        st.z0(21, bArr[i61] & DhcpPacket.DHCP_DOMAIN_NAME);
        switch ((bArr[i61] >> 4) & 15) {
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
                i5 = 0;
                i4 = 1;
                i6 = 1;
                break;
            case 6:
                i6 = 0;
                i5 = 0;
                i4 = 1;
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
        int i62 = pt.f9191a;
        if (i62 == 3736008 || i62 == 7864773 || i62 == 13697480 || pt.W == 0) {
            st.z0(18, i4);
            st.z0(19, i6);
            st.z0(20, i5);
        } else {
            st.z0(18, i4);
            st.z0(23, i6);
            st.z0(24, i5);
        }
        int i63 = (bArr[i2 + 8] >> 4) & 15;
        if (i63 != 1) {
            if (i63 == 2) {
                i8 = 1;
            } else if (i63 != 3) {
                i8 = 0;
            } else {
                i8 = 0;
                i7 = 1;
            }
            i7 = i8;
        } else {
            i7 = 0;
            i8 = 1;
        }
        switch (pt.f9191a) {
            case 3736008:
            case 3801544:
            case 13697480:
            case 13763016:
                st.z0(22, 0);
                st.z0(23, i8);
                st.z0(24, i7);
                break;
            default:
                if (pt.W == 0) {
                    st.z0(22, 0);
                    st.z0(23, i8);
                    st.z0(24, i7);
                } else {
                    st.z0(22, 0);
                    st.z0(19, i8);
                    st.z0(20, i7);
                }
                break;
        }
        int i64 = pt.f9191a;
        if (i64 == 590279 || i64 == 655815) {
            int i65 = i2 + 5;
            if (this.f10275l != ((bArr[i65] >> 2) & 1)) {
                int i66 = (bArr[i65] >> 2) & 1;
                this.f10275l = i66;
                if (i66 == 0 && st.j0().equals("com.syu.carinfo.air.Air_Activity_All_NewAdd_HP")) {
                    l0.b0.l0(6, 0);
                    l0.b0.l0(6, 1);
                }
            }
        }
        int i67 = i2 + 5;
        st.z0(67, (bArr[i67] >> 2) & 1);
        st.z0(17, (bArr[i67] >> 3) & 1);
        st.z0(37, (bArr[i67] >> 7) & 1);
        if (((bArr[i67] >> 6) & 1) == 1 && !SystemProperties.getBoolean("persist.fyt.showduduair", false)) {
            int i68 = pt.f9191a;
            if (i68 == 6357445 || i68 == 6422981 || i68 == 6488517 || i68 == 6554053 || i68 == 6619589 || i68 == 6685125 || i68 == 6750661 || i68 == 6816197) {
                if (st.j0().equals("com.syu.carinfo.lz.lexusis.KYCLexusFrontAirControlAct")) {
                    l0.b0.l0(6, 0);
                    l0.b0.l0(6, 1);
                } else {
                    l0.b0.l0(62, 0);
                    l0.b0.l0(62, 1);
                }
            } else if (st.j0().equals("com.syu.carinfo.air.Air_Activity_All_Toyota_prado_HP")) {
                l0.b0.l0(6, 0);
                l0.b0.l0(6, 1);
            } else {
                l0.b0.l0(62, 0);
                l0.b0.l0(62, 1);
            }
        }
        int i69 = i2 + 6;
        st.z0(65, (bArr[i69] >> 7) & 1);
        st.z0(16, (bArr[i69] >> 6) & 1);
        st.z0(54, (bArr[i69] >> 5) & 1);
        st.z0(33, (bArr[i69] >> 4) & 1);
        st.z0(12, (bArr[i69] >> 3) & 1);
        st.z0(62, (bArr[i69] >> 2) & 1);
        st.z0(11, (bArr[i69] >> 1) & 1);
        st.z0(13, (bArr[i69] >> 0) & 1);
        int i70 = bArr[i2 + 7] & 255;
        if (i70 == 255) {
            u0.d.A3(0);
        } else {
            u0.d.A3((i70 * 10) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR);
        }
    }

    @Override // k0.nt
    public void W2() {
        this.f10277n.j();
        u0.c.f17381m.d(this.f10287x);
        l0.b0.p0(this.f10288y);
        st.r0(this.f10283t);
        w0.e.f17810a.d(this.f10283t);
        w0.e.f17814e.d(this.f10283t);
        u0.c.f17369a.d(this.f10283t);
        u0.c.f17383o.d(this.f10280q);
        u0.c.f17385q.d(this.f10281r);
        u0.c.f17384p.d(this.f10282s);
        st.r0(this.f10276m);
        qt.f9701b.d(this.f10285v);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 182) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            if (iArr == null || iArr.length < 2) {
                return;
            }
            z.k.s(227, 131, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 1) {
            if (iArr == null || iArr.length < 2) {
                return;
            }
            if (iArr[0] == 96) {
                c3(iArr[1]);
                return;
            } else if (iArr[0] == 97) {
                d3(iArr[1]);
                return;
            } else {
                z.k.s(227, 132, 2, iArr[0], iArr[1]);
                return;
            }
        }
        if (i2 == 2) {
            if (iArr == null || iArr.length < 2) {
                return;
            }
            z.k.s(227, 144, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 != 3) {
            if (i2 == 30) {
                if (iArr == null || iArr.length <= 0) {
                    return;
                }
                st.z0(171, iArr[0]);
                return;
            }
            if (i2 == 1029 && T2(iArr, 3)) {
                int iW = (iArr[1] * 255) / a.f.w();
                int i3 = 255 - ((iArr[2] * 255) / a.f.i());
                if (iArr[0] == 1) {
                    z.k.s(227, 133, 3, iW & 255, i3 & 255, 0);
                    return;
                } else {
                    if (iArr[0] == 0) {
                        z.k.s(227, 133, 3, iW & 255, i3 & 255, 1);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (iArr == null || iArr.length <= 0) {
            return;
        }
        if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
            if (pt.W != 1) {
                switch (iArr[0]) {
                    case 9:
                        z.k.s(227, 51, 4, 11, this.f10289z[this.A % 2], 0, 0);
                        break;
                    case 10:
                        z.k.s(227, 51, 4, 12, this.f10289z[this.A % 2], 0, 0);
                        break;
                    case 11:
                        z.k.s(227, 51, 4, 9, this.f10289z[this.A % 2], 0, 0);
                        break;
                    case 12:
                        z.k.s(227, 51, 4, 10, this.f10289z[this.A % 2], 0, 0);
                        break;
                    default:
                        z.k.s(227, 51, 4, iArr[0], this.f10289z[this.A % 2], 0, 0);
                        break;
                }
            } else {
                int i4 = iArr[0];
                if (i4 == 17) {
                    switch (pt.f9191a) {
                        case 3736008:
                        case 3801544:
                        case 13697480:
                        case 13763016:
                            z.k.s(227, 51, 4, 17, this.f10289z[this.A % 2], 0, 0);
                            break;
                        default:
                            z.k.s(227, 51, 4, 42, this.f10289z[this.A % 2], 0, 0);
                            break;
                    }
                } else if (i4 == 42) {
                    switch (pt.f9191a) {
                        case 3736008:
                        case 3801544:
                        case 13697480:
                        case 13763016:
                            z.k.s(227, 51, 4, 42, this.f10289z[this.A % 2], 0, 0);
                            break;
                        default:
                            z.k.s(227, 51, 4, 17, this.f10289z[this.A % 2], 0, 0);
                            break;
                    }
                } else {
                    switch (i4) {
                        case 9:
                            z.k.s(227, 51, 4, 11, this.f10289z[this.A % 2], 0, 0);
                            break;
                        case 10:
                            z.k.s(227, 51, 4, 12, this.f10289z[this.A % 2], 0, 0);
                            break;
                        case 11:
                            z.k.s(227, 51, 4, 9, this.f10289z[this.A % 2], 0, 0);
                            break;
                        case 12:
                            z.k.s(227, 51, 4, 10, this.f10289z[this.A % 2], 0, 0);
                            break;
                        default:
                            z.k.s(227, 51, 4, iArr[0], this.f10289z[this.A % 2], 0, 0);
                            break;
                    }
                }
            }
        } else if (pt.W == 1) {
            int i5 = iArr[0];
            if (i5 == 17) {
                switch (pt.f9191a) {
                    case 3736008:
                    case 3801544:
                    case 13697480:
                    case 13763016:
                        z.k.s(227, 51, 4, 17, this.f10289z[this.A % 2], 0, 0);
                        break;
                    default:
                        z.k.s(227, 51, 4, 42, this.f10289z[this.A % 2], 0, 0);
                        break;
                }
            } else if (i5 == 42) {
                switch (pt.f9191a) {
                    case 3736008:
                    case 7864773:
                    case 13697480:
                    case 13763016:
                        z.k.s(227, 51, 4, 42, this.f10289z[this.A % 2], 0, 0);
                        break;
                    default:
                        z.k.s(227, 51, 4, 17, this.f10289z[this.A % 2], 0, 0);
                        break;
                }
            } else {
                z.k.s(227, 51, 4, iArr[0], this.f10289z[this.A % 2], 0, 0);
            }
        } else {
            z.k.s(227, 51, 4, iArr[0], this.f10289z[this.A % 2], 0, 0);
        }
        int i6 = this.A + 1;
        this.A = i6;
        this.A = i6 % 2;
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
            int i7 = i5 % 6;
            if (i7 != 0 || i5 == 0) {
                iArr[7] = i7;
            } else {
                iArr[7] = 6;
            }
            iArr[8] = 0;
            iArr[9] = 0;
        } else if (i3 != 4) {
            if (i3 == 8 || i3 == 9) {
                int i8 = u0.b.v3;
                iArr[4] = i8 & 255;
                iArr[5] = (i8 >> 8) & 255;
                int i9 = u0.b.u3;
                iArr[6] = i9 & 255;
                iArr[7] = (i9 >> 8) & 255;
                int i10 = u0.b.w3;
                iArr[8] = i10 / 60;
                iArr[9] = i10 % 60;
            }
        } else if (o0.e.H == 1) {
            iArr[4] = 0;
            iArr[5] = o0.e.B & 255;
            iArr[6] = o0.e.C & 255;
            int i11 = o0.e.f16789r;
            iArr[7] = i11 / BatchedScanSettings.MAX_INTERVAL_SEC;
            iArr[8] = (i11 % BatchedScanSettings.MAX_INTERVAL_SEC) / 60;
            iArr[9] = i11 % 60;
        } else {
            int i12 = o0.e.C;
            iArr[4] = i12 & 255;
            iArr[5] = (i12 >> 8) & 255;
            int i13 = o0.e.B;
            iArr[6] = i13 & 255;
            iArr[7] = (i13 >> 8) & 255;
            int i14 = o0.e.f16789r;
            iArr[8] = i14 / 60;
            iArr[9] = i14 % 60;
        }
        int[] iArr2 = new int[11];
        iArr2[0] = 227;
        while (i2 < 10) {
            int i15 = i2 + 1;
            iArr2[i15] = iArr[i2];
            i2 = i15;
        }
        z.k.s(iArr2);
    }

    @Override // o1.q
    public void b(byte[] bArr) {
        int i2;
        int i3;
        int i4;
        if (bArr != null) {
            a.f.p().t(LogType.CANBUS, "OBD Rcv--> " + o1.b0.d(bArr, 0, bArr.length));
            int[] iArr = new int[bArr.length];
            int length = bArr.length - 1;
            for (int i5 = 0; i5 < length; i5++) {
                iArr[i5] = bArr[i5] & 255;
            }
            o1.x.B(pt.f9201f, 1052, iArr);
        }
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        if (this.f10272i + bArr.length > 1024) {
            this.f10272i = 0;
            this.f10273j = 0;
            this.f10274k = 0;
        }
        System.arraycopy(bArr, 0, this.f10271h, this.f10272i, bArr.length);
        int length2 = this.f10272i + bArr.length;
        this.f10272i = length2;
        int i6 = this.f10274k;
        if (i6 != 0) {
            if (i6 >= length2) {
                return;
            }
            byte b2 = this.f10271h[1];
            int i7 = 2;
            while (true) {
                i4 = this.f10274k;
                if (i7 >= i4) {
                    break;
                }
                b2 = (byte) (b2 + this.f10271h[i7]);
                i7++;
            }
            byte b3 = (byte) (b2 ^ 255);
            byte[] bArr2 = this.f10271h;
            if (b3 == bArr2[i4]) {
                U2(bArr2, 1, i4 - 1);
                z.a.f18154i.i(new byte[]{-1});
                this.f10273j = this.f10274k + 1;
            } else {
                this.f10273j = 1;
            }
            this.f10274k = 0;
        }
        int i8 = this.f10272i - 2;
        while (true) {
            i2 = this.f10273j;
            if (i2 >= i8) {
                break;
            }
            byte[] bArr3 = this.f10271h;
            if (bArr3[i2] == 46) {
                int i9 = bArr3[i2 + 2] & 255;
                this.f10274k = i9;
                int i10 = i9 + i2 + 3;
                this.f10274k = i10;
                if (i10 >= this.f10272i) {
                    this.f10274k = i10 - i2;
                    break;
                }
                byte b4 = bArr3[i2 + 1];
                int i11 = i2 + 2;
                while (true) {
                    i3 = this.f10274k;
                    if (i11 >= i3) {
                        break;
                    }
                    b4 = (byte) (b4 + this.f10271h[i11]);
                    i11++;
                }
                byte b5 = (byte) (b4 ^ 255);
                byte[] bArr4 = this.f10271h;
                if (b5 == bArr4[i3]) {
                    int i12 = this.f10273j;
                    U2(bArr4, i12 + 1, (i3 - i12) - 1);
                    z.a.f18154i.i(new byte[]{-1});
                    this.f10273j = this.f10274k;
                } else {
                    this.f10273j++;
                }
                this.f10274k = 0;
            }
            this.f10273j++;
        }
        if (i2 != 0) {
            int i13 = this.f10272i - i2;
            this.f10272i = i13;
            if (i13 != 0) {
                byte[] bArr5 = this.f10271h;
                System.arraycopy(bArr5, i2, bArr5, 0, i13);
            }
            this.f10273j = 0;
        }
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
                iArr[3] = 16;
                break;
            case 4:
                int i2 = o0.e.H;
                if (i2 == 1) {
                    iArr[2] = 2;
                    iArr[3] = 16;
                } else if (i2 == 2) {
                    iArr[2] = 9;
                    iArr[3] = 16;
                } else if (i2 == 3) {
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
                int i3 = u0.b.f17301a0;
                if (i3 == 0) {
                    iArr[2] = 0;
                    iArr[3] = 0;
                } else if (i3 == 1) {
                    iArr[2] = 7;
                    iArr[3] = 48;
                }
                break;
        }
    }

    public final void c3(int i2) {
        B = i2;
        z.k.s(227, 132, 2, 96, i2);
        st.z0(129, B);
        int iB = this.f10277n.b(1, 0);
        int i3 = B;
        if (iB != i3) {
            this.f10277n.g(1, i3);
        }
    }

    public final void d3(int i2) {
        C = i2;
        z.k.s(227, 132, 2, 97, i2);
        st.z0(130, C);
        int iB = this.f10277n.b(2, 0);
        int i3 = C;
        if (iB != i3) {
            this.f10277n.g(2, i3);
        }
    }

    public final void j3(byte b2, String str) {
        if (str == null) {
            str = u0.b.D == 9 ? "  " : "Unkown";
        }
        int length = str.length();
        if (length > 14) {
            length = 14;
        }
        int i2 = length * 2;
        int[] iArr = new int[i2 + 4];
        iArr[0] = 227;
        iArr[1] = b2;
        iArr[2] = i2 + 1;
        iArr[3] = 17;
        for (int i3 = 0; i3 < length; i3++) {
            int iCodePointAt = str.codePointAt(i3);
            int i4 = i3 << 1;
            iArr[i4 + 5] = (iCodePointAt >> 8) & 255;
            iArr[i4 + 4] = iCodePointAt & 255;
        }
        z.k.s(iArr);
    }

    public final void k3() {
        try {
            if (st.j0().equals("com.syu.carinfo.rzc.sanlin.KYCToyotaAllCarSet")) {
                return;
            }
            Intent intent = new Intent();
            intent.setClassName("com.syu.canbus", "com.syu.carinfo.rzc.sanlin.KYCToyotaAllCarSet");
            intent.addCategory(Intent.CATEGORY_DEFAULT);
            intent.setFlags(268435456);
            App.c().startActivity(intent);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void l3() {
        try {
            if (st.j0().equals("com.syu.carinfo.lz.lexusis.KYCLexusCd")) {
                return;
            }
            Intent intent = new Intent();
            intent.setClassName("com.syu.canbus", "com.syu.carinfo.lz.lexusis.KYCLexusCd");
            intent.addCategory(Intent.CATEGORY_DEFAULT);
            intent.setFlags(268435456);
            App.c().startActivity(intent);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void m3() {
        try {
            if (st.j0().equals("com.syu.carinfo.lz.lexusis.KYCLexusRadio")) {
                return;
            }
            Intent intent = new Intent();
            intent.setClassName("com.syu.canbus", "com.syu.carinfo.lz.lexusis.KYCLexusRadio");
            intent.addCategory(Intent.CATEGORY_DEFAULT);
            intent.setFlags(268435456);
            App.c().startActivity(intent);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
