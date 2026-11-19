package k0;

import android.net.dhcp.DhcpPacket;
import android.os.SystemProperties;
import android.provider.CalendarContract;

/* JADX INFO: loaded from: classes2.dex */
public class ue extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10993c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f10994d = {new int[]{18, 3}, new int[]{19, 4}, new int[]{20, 7}, new int[]{21, 8}, new int[]{22, 12}, new int[]{23, 13}, new int[]{33, 0}, new int[]{34, 1}, new int[]{35, 5}, new int[]{36, 6}, new int[]{37, 2}, new int[]{38, 26}, new int[]{39, 18}, new int[]{40, 12}, new int[]{41, 24}, new int[]{42, 18}, new int[]{43, 38}, new int[]{44, 3}, new int[]{45, 4}, new int[]{80, 18}, new int[]{81, 26}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10995e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10996f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10997g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10998h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f10999i = new a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f11000j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Runnable f11001k = new b();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Runnable f11002l = new c();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Runnable f11003m = new d();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Runnable f11004n = new e();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public byte f11005o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Runnable f11006p = new f();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ue.this.f11000j == 0) {
                l0.c0.x();
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ue ueVar = ue.this;
            if (ueVar.f11000j != 4) {
                ueVar.f11000j = 4;
                l0.b0.p0(ueVar.f11002l);
                l0.b0.b(ue.this.f11002l);
            }
            if (ue.this.f11000j > 0) {
                l0.c0.u0();
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ue ueVar = ue.this;
            int i2 = ueVar.f11000j;
            if (i2 > 0) {
                ueVar.f11000j = i2 - 1;
            }
            if (ueVar.f11000j == 0) {
                z.k.s(227, 132, 7, 0, 0, 0, 0, 0, 0, 0);
                l0.b0.p0(ue.this.f11002l);
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.c0.d();
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (o1.u.S("com.syu.fourcamera2") || SystemProperties.getInt("persist.lsec.fourcamera2.show", 0) != 0) {
                z.k.s(227, 144, 2, 36, 0);
            }
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ue ueVar = ue.this;
            byte b2 = (byte) (ueVar.f11005o + 1);
            ueVar.f11005o = b2;
            if (b2 > 5) {
                l0.b0.o0(ueVar.f11006p);
                ue.this.f11005o = (byte) 0;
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
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 1;
        otVar.f8824a = null;
        otVar.f8838o = 1;
        u0.c.f17381m.a(l0.c0.f13064n, 1);
        l0.b0.b(this.f10999i);
        y0.g.f18089d.a(this.f11001k, 1);
        y0.g.f18090e.a(this.f11001k, 1);
        w0.e.f17810a.a(this.f10999i, 1);
        w0.e.f17814e.a(this.f10999i, 1);
        u0.c.f17388t.a(this.f10999i, 1);
        u0.c.f17387s.a(this.f10999i, 1);
        u0.c.f17369a.a(this.f10999i, 1);
        y0.g.f18094i.a(this.f11003m, 1);
        st.y(this.f11004n);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2;
        byte b3 = bArr[i2];
        if (b3 == 1) {
            if (pt.a()) {
                int i4 = bArr[i2 + 2] & 255;
                this.f10993c = i4;
                int i5 = 0;
                while (true) {
                    iArr = this.f10994d;
                    if (i5 >= iArr.length) {
                        break;
                    }
                    int i6 = this.f10993c;
                    if (i6 == iArr[i5][0]) {
                        if (i6 == 0) {
                            break;
                        }
                        this.f10992b = i5;
                        break;
                    }
                    i5++;
                }
                if (i4 == 18) {
                    if (pt.f9195c != 16) {
                        l0.b0.l0(3, 0);
                        l0.b0.l0(3, 1);
                        return;
                    }
                    return;
                }
                if (i4 == 19) {
                    if (pt.f9195c != 16) {
                        l0.b0.l0(4, 0);
                        l0.b0.l0(4, 1);
                        return;
                    }
                    return;
                }
                if (i4 != 0) {
                    if (i5 >= iArr.length || (b2 = this.f11005o) != 0) {
                        return;
                    }
                    this.f11005o = (byte) (b2 + 1);
                    l0.b0.l0(iArr[i5][1], 0);
                    l0.b0.a(this.f11006p);
                    return;
                }
                int i7 = this.f10992b;
                if (i7 < iArr.length && i7 != 255) {
                    l0.b0.l0(iArr[i7][1], 1);
                    l0.b0.o0(this.f11006p);
                    this.f11005o = (byte) 0;
                }
                this.f10992b = 255;
                return;
            }
            return;
        }
        if (b3 == 36) {
            int i8 = i2 + 2;
            if ((bArr[i8] & 255) >= 128) {
                st.m(bArr[i8], 0, 128, true, 50);
                return;
            } else {
                st.i(bArr[i8], 0, false, 50);
                return;
            }
        }
        if (b3 == 38) {
            int i9 = bArr[i2 + 2] & 255;
            int i10 = bArr[i2 + 3] & 255;
            int i11 = bArr[i2 + 4] & 255;
            int i12 = bArr[i2 + 5] & 255;
            st.z0(98, ((i9 << 8) | i10) & 65535);
            int i13 = 65535 & ((i11 << 8) | i12);
            st.z0(99, i13);
            st.z0(1032, i13);
            int i14 = bArr[i2 + 6] & 255;
            if (i14 == 0) {
                u0.d.A3(0);
            } else {
                u0.d.A3((i14 * 5) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR);
            }
            switch (pt.f9191a) {
                case 262576:
                case 328112:
                case 393648:
                case 459184:
                case 524720:
                case 590256:
                case 655792:
                case 721328:
                case 1049008:
                    break;
                default:
                    int i15 = i2 + 7;
                    l0.c0.N1((bArr[i15] >> 5) & 1, (bArr[i15] >> 6) & 1, 0);
                    break;
            }
            return;
        }
        if (b3 == 103) {
            switch (pt.f9191a) {
                case 262576:
                case 328112:
                case 393648:
                case 459184:
                case 524720:
                case 590256:
                case 655792:
                case 721328:
                case 1049008:
                    int i16 = i2 + 2;
                    l0.c0.N1(bArr[i16] == 2 ? 1 : 0, bArr[i16] == 1 ? 1 : 0, bArr[i16] == 3 ? 1 : 0);
                    break;
            }
            return;
        }
        if (b3 == 4) {
            u0.d.R2(l0.c0.Q0(bArr[i2 + 2] & 255));
            u0.d.S2(l0.c0.Q0(bArr[i2 + 3] & 255));
            u0.d.T2(l0.c0.Q0(bArr[i2 + 4] & 255));
            u0.d.U2(l0.c0.Q0(bArr[i2 + 5] & 255));
            return;
        }
        if (b3 == 5) {
            int i17 = i2 + 2;
            int i18 = bArr[i17] & 255;
            int i19 = i2 + 3;
            int i20 = bArr[i19] & 255;
            int i21 = i2 + 4;
            int i22 = bArr[i21] & 255;
            int i23 = i2 + 5;
            int i24 = bArr[i23] & 255;
            if (i18 == 0 && i20 == 0 && i22 == 0 && i24 == 0) {
                u0.d.C2(0);
            } else if ((l0.c0.f13057g != i18 || l0.c0.f13058h != i20 || l0.c0.f13059i != i22 || l0.c0.f13060j != i24) && u0.b.f17342o == 0) {
                u0.d.C2(1);
                l0.c0.f13061k = 4;
                l0.b0.b(l0.c0.f13062l);
            }
            l0.c0.f13057g = i18;
            l0.c0.f13058h = i20;
            l0.c0.f13059i = i22;
            l0.c0.f13060j = i24;
            u0.d.D2(l0.c0.Q0(bArr[i17] & 255));
            u0.d.E2(l0.c0.Q0(bArr[i19] & 255));
            u0.d.F2(l0.c0.Q0(bArr[i21] & 255));
            u0.d.G2(l0.c0.Q0(bArr[i23] & 255));
            return;
        }
        if (b3 != 33) {
            if (b3 != 34) {
                return;
            }
            int i25 = bArr[i2 + 2] & 255;
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(2, (i25 >> 1) & 1);
                st.z0(1, (i25 >> 0) & 1);
            } else {
                st.z0(1, (i25 >> 0) & 1);
                st.z0(2, (i25 >> 1) & 1);
            }
            st.z0(3, (i25 >> 2) & 1);
            st.z0(4, (i25 >> 3) & 1);
            st.z0(5, (i25 >> 4) & 1);
            st.z0(0, (i25 >> 5) & 1);
            return;
        }
        byte b4 = bArr[i2 + 2];
        byte b5 = bArr[i2 + 3];
        int i26 = i2 + 4;
        byte b6 = bArr[i26];
        int i27 = i2 + 5;
        byte b7 = bArr[i27];
        byte b8 = bArr[i2 + 6];
        st.z0(10, (b4 >> 7) & 1);
        st.z0(11, (b4 >> 6) & 1);
        st.z0(12, (b4 >> 5) & 1);
        st.z0(13, (b4 >> 4) & 1);
        st.z0(16, (b4 >> 3) & 1);
        st.z0(14, (b4 >> 2) & 1);
        st.z0(42, (b4 >> 1) & 1);
        st.z0(65, (b4 >> 0) & 1);
        st.z0(18, (b5 >> 7) & 1);
        st.z0(19, (b5 >> 6) & 1);
        st.z0(20, (b5 >> 5) & 1);
        st.z0(21, b5 & DhcpPacket.DHCP_DOMAIN_NAME);
        st.z0(55, (b8 >> 7) & 1);
        if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
            b6 = bArr[i27];
            b7 = bArr[i26];
        }
        if (b6 == -1) {
            st.z0(27, -3);
        } else if (b6 == 0) {
            st.z0(27, -2);
        } else if (b6 <= 29 || b6 >= 65) {
            st.z0(27, -1);
        } else {
            st.z0(27, b6 * 5);
        }
        if (b7 == -1) {
            st.z0(28, -3);
            return;
        }
        if (b7 == 0) {
            st.z0(28, -2);
        } else if (b7 <= 29 || b7 >= 65) {
            st.z0(28, -1);
        } else {
            st.z0(28, b7 * 5);
        }
    }

    @Override // k0.nt
    public void W2() {
        y0.g.f18089d.d(this.f11001k);
        y0.g.f18090e.d(this.f11001k);
        w0.e.f17810a.d(this.f10999i);
        w0.e.f17814e.d(this.f10999i);
        u0.c.f17388t.d(this.f10999i);
        u0.c.f17387s.d(this.f10999i);
        u0.c.f17369a.d(this.f10999i);
        y0.g.f18094i.d(this.f11003m);
        u0.c.f17381m.d(l0.c0.f13064n);
        l0.b0.p0(this.f10999i);
        l0.b0.p0(l0.c0.f13065o);
        st.p0(this.f11004n);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 100) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
    }
}
