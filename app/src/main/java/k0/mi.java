package k0;

import android.net.dhcp.DhcpPacket;
import android.os.SystemProperties;
import android.text.Spanned;

/* JADX INFO: loaded from: classes2.dex */
public class mi extends nt {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static int f8015r = 255;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8017c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f8018d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{7, 2}, new int[]{8, 13}, new int[]{9, 18}, new int[]{10, 26}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8019e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte f8020f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f8021g = new a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f8022h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8023i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Runnable f8024j = new b();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f8025k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Runnable f8026l = new c();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Runnable f8027m = new d();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f8028n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Runnable f8029o = new e();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Runnable f8030p = new f();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Runnable f8031q = new g();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            mi miVar = mi.this;
            byte b2 = (byte) (miVar.f8020f + 1);
            miVar.f8020f = b2;
            if (b2 > 5) {
                l0.b0.o0(miVar.f8021g);
                mi.this.f8020f = (byte) 0;
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            mi miVar = mi.this;
            miVar.f8023i = y0.f.Q0;
            if (u0.b.D == 13) {
                int i2 = y0.f.Q0;
                if (i2 == 0) {
                    int i3 = miVar.f8022h & 254;
                    miVar.f8022h = i3;
                    z.k.s(227, 132, 1, i3);
                } else {
                    if (i2 != 1) {
                        return;
                    }
                    int i4 = miVar.f8022h | 1;
                    miVar.f8022h = i4;
                    z.k.s(227, 132, 1, i4);
                }
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            mi miVar = mi.this;
            int i2 = miVar.f8025k;
            int i3 = u0.b.m4;
            if (i2 != i3) {
                miVar.f8025k = i3;
                if (u0.b.D == 13) {
                    int i4 = u0.b.m4;
                    if (i4 == 0) {
                        int i5 = miVar.f8022h & i.a.Theme_dialogTitleDecorLayout;
                        miVar.f8022h = i5;
                        z.k.s(227, 132, 1, i5);
                    } else {
                        if (i4 != 1) {
                            return;
                        }
                        int i6 = miVar.f8022h | 2;
                        miVar.f8022h = i6;
                        z.k.s(227, 132, 1, i6);
                    }
                }
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.f17342o == 1 || o1.u.S("com.syu.fourcamera2") || SystemProperties.getInt("persist.lsec.fourcamera2.show", 0) != 0) {
                z.k.s(227, 255, 1, 15);
            }
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(mi.this.f8030p);
            mi.this.f8028n = 12;
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            mi miVar = mi.this;
            int i2 = miVar.f8028n - 1;
            miVar.f8028n = i2;
            if (i2 <= 0) {
                l0.b0.p0(miVar.f8030p);
                mi.this.f8028n = 13;
                return;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            if (u0.b.f17301a0 != 1 || u0.b.D == 13) {
                return;
            }
            z.k.s(227, 131, 1, 2);
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = mi.f8015r;
            int i3 = u0.b.D;
            if (i2 != i3) {
                if (i3 != 13) {
                    z.k.s(227, 131, 1, 2);
                }
                mi.f8015r = u0.b.D;
            }
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        u0.c.f17381m.a(l0.c0.f13064n, 1);
        u0.c.f17369a.a(this.f8031q, 1);
        st.y(this.f8027m);
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 1;
        otVar.f8833j = 0;
        otVar.f8838o = 1;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2;
        byte b3 = bArr[i2];
        if (b3 == 9) {
            st.z0(138, 255 & bArr[i2 + 2]);
            st.y0(135, new String(bArr, i2 + 3, 16));
            st.y0(136, new String(bArr, i2 + 19, 16));
            st.y0(137, new String(bArr, i2 + 35, 16));
        }
        if (b3 == 127) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        switch (b3) {
            case 1:
                byte b4 = bArr[i2 + 2];
                byte b5 = bArr[i2 + 3];
                this.f8017c = b4 & 255;
                int i4 = 0;
                while (true) {
                    iArr = this.f8018d;
                    if (i4 < iArr.length) {
                        int i5 = this.f8017c;
                        if (i5 != iArr[i4][0]) {
                            i4++;
                        } else if (i5 != 0) {
                            this.f8016b = i4;
                        }
                    }
                }
                int i6 = this.f8017c;
                if (i6 == 3) {
                    if ((b5 & 255) == 1) {
                        if (u0.b.D != 13) {
                            l0.b0.l0(4, 0);
                            l0.b0.l0(4, 1);
                        } else {
                            z.k.s(227, 130, 2, 3, 1);
                            z.k.s(227, 130, 2, 3, 0);
                        }
                    }
                    break;
                } else if (i6 == 4) {
                    if ((b5 & 255) == 1) {
                        if (u0.b.D != 13) {
                            l0.b0.l0(3, 0);
                            l0.b0.l0(3, 1);
                        } else {
                            z.k.s(227, 130, 2, 4, 1);
                            z.k.s(227, 130, 2, 4, 0);
                        }
                    }
                    break;
                } else if (i6 == 10) {
                    if ((b5 & 255) == 1) {
                        int i7 = h0.c.E;
                        if (i7 == 3 || i7 == 4 || i7 == 5) {
                            l0.b0.l0(26, 0);
                            l0.b0.l0(26, 1);
                        } else {
                            l0.b0.l0(6, 0);
                            l0.b0.l0(6, 1);
                        }
                    }
                    break;
                } else {
                    int i8 = b5 & 255;
                    if (i8 != 1) {
                        if (i8 == 0) {
                            int i9 = this.f8016b;
                            if (i9 < iArr.length && i9 != 255) {
                                l0.b0.l0(iArr[i9][1], 1);
                                l0.b0.o0(this.f8021g);
                                this.f8020f = (byte) 0;
                            }
                            this.f8016b = 255;
                        }
                        break;
                    } else if (i4 < iArr.length && (b2 = this.f8020f) == 0) {
                        this.f8020f = (byte) (b2 + 1);
                        l0.b0.l0(iArr[i4][1], 0);
                        l0.b0.a(this.f8021g);
                        break;
                    }
                }
                break;
            case 2:
                byte b6 = bArr[i2 + 2];
                byte b7 = bArr[i2 + 3];
                int i10 = i2 + 4;
                byte b8 = bArr[i10];
                int i11 = i2 + 5;
                byte b9 = bArr[i11];
                st.z0(10, (b6 >> 7) & 1);
                st.z0(11, (b6 >> 6) & 1);
                st.z0(13, (b6 >> 3) & 1);
                st.z0(18, (b7 >> 7) & 1);
                st.z0(19, (b7 >> 6) & 1);
                st.z0(20, (b7 >> 5) & 1);
                st.z0(21, b7 & DhcpPacket.DHCP_DOMAIN_NAME);
                int i12 = b8;
                int i13 = b9;
                if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                    i12 = bArr[i11] & 255;
                    i13 = bArr[i10] & 255;
                }
                int i14 = i12 & 255;
                if (i12 == 1) {
                    st.z0(27, -2);
                } else if (i12 == -1) {
                    st.z0(27, -3);
                } else {
                    st.z0(27, i14);
                }
                int i15 = i13 & 255;
                if (i13 == 1) {
                    st.z0(28, -2);
                } else if (i13 != -1) {
                    st.z0(28, i15);
                } else {
                    st.z0(28, -3);
                }
                break;
            case 3:
                int i16 = i2 + 2;
                st.z0(139, (bArr[i16] >> 6) & 1);
                if (this.f8019e != (bArr[i16] & DhcpPacket.DHCP_DOMAIN_NAME)) {
                    this.f8019e = bArr[i16] & DhcpPacket.DHCP_DOMAIN_NAME;
                    if (this.f8028n >= 13) {
                        st.z0(98, (bArr[i16] & DhcpPacket.DHCP_DOMAIN_NAME) + 1);
                    }
                    if (this.f8019e == 2 && u0.b.D == 13) {
                        l0.b0.l0(5, 0);
                        l0.b0.l0(5, 1);
                        u0.b.f17306c.c(0);
                    }
                }
                st.z0(132, bArr[i2 + 3] & 127);
                break;
            case 4:
                st.z0(115, bArr[i2 + 2] & 255);
                int i17 = i2 + 5;
                st.z0(116, bArr[i17] & 255);
                switch (bArr[i17]) {
                    case 0:
                        st.z0(119, ((bArr[i2 + 3] << 8) & 65280) | (255 & bArr[i2 + 4]));
                        break;
                    case 1:
                        st.z0(120, ((bArr[i2 + 3] << 8) & 65280) | (255 & bArr[i2 + 4]));
                        break;
                    case 2:
                        st.z0(121, ((bArr[i2 + 3] << 8) & 65280) | (255 & bArr[i2 + 4]));
                        break;
                    case 3:
                        st.z0(122, ((bArr[i2 + 3] << 8) & 65280) | (255 & bArr[i2 + 4]));
                        break;
                    case 4:
                        st.z0(123, ((bArr[i2 + 3] << 8) & 65280) | (255 & bArr[i2 + 4]));
                        break;
                    case 5:
                        st.z0(124, ((bArr[i2 + 3] << 8) & 65280) | (255 & bArr[i2 + 4]));
                        break;
                    case 6:
                        st.z0(125, ((bArr[i2 + 3] << 8) & 65280) | (255 & bArr[i2 + 4]));
                        break;
                }
                int i18 = i2 + 6;
                st.z0(118, (bArr[i18] >> 7) & 1);
                st.z0(117, bArr[i18] & DhcpPacket.DHCP_DOMAIN_NAME);
                break;
            case 5:
                st.z0(113, bArr[i2 + 2] & 255);
                int i19 = i2 + 3;
                st.z0(114, bArr[i19] & DhcpPacket.DHCP_DOMAIN_NAME);
                st.z0(102, (bArr[i19] >> 4) & 15);
                st.z0(101, ((bArr[i2 + 6] << 8) & 65280) | (bArr[i2 + 7] & 255));
                st.z0(99, bArr[i2 + 8] & 255);
                st.z0(100, bArr[i2 + 9] & 255);
                break;
            case 6:
                int i20 = i2 + 2;
                st.z0(106, (bArr[i20] >> 4) & 15);
                st.z0(107, (bArr[i20] >> 0) & 15);
                int i21 = i2 + 3;
                st.z0(108, (bArr[i21] >> 4) & 15);
                st.z0(109, (bArr[i21] >> 0) & 15);
                int i22 = i2 + 4;
                st.z0(110, (bArr[i22] >> 4) & 15);
                st.z0(111, (bArr[i22] >> 0) & 15);
                break;
            case 7:
                String str = new String(bArr, i2 + 3, i3 - 3);
                byte b10 = bArr[i2 + 2];
                if (b10 == 0) {
                    st.y0(104, str);
                    break;
                } else if (b10 == 1) {
                    st.y0(103, str);
                    break;
                } else if (b10 == 3) {
                    st.y0(105, str);
                    break;
                }
                break;
            default:
                switch (b3) {
                    case 14:
                        st.z0(140, bArr[i2 + 2] & 255);
                        st.z0(141, ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 3] & 255));
                        st.z0(142, ((bArr[i2 + 6] << 8) & 65280) | (bArr[i2 + 5] & 255));
                        st.z0(143, bArr[i2 + 7] & 255);
                        st.z0(144, bArr[i2 + 8] & 255);
                        st.z0(145, bArr[i2 + 9] & 255);
                        st.z0(146, ((bArr[i2 + 11] << 8) & 65280) | (bArr[i2 + 10] & 255));
                        st.z0(147, (bArr[i2 + 12] & 255) | ((bArr[i2 + 14] << 16) & Spanned.SPAN_PRIORITY) | ((bArr[i2 + 13] << 8) & 65280));
                        break;
                    case 15:
                        st.i(bArr[i2 + 2], bArr[i2 + 3], false, 480);
                        break;
                    case 16:
                        int i23 = i2 + 2;
                        st.z0(133, (bArr[i23] >> 5) & 7);
                        st.z0(134, (bArr[i23] >> 0) & 31);
                        break;
                    case 17:
                        int i24 = bArr[i2 + 2] & 255;
                        if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                            st.z0(2, (i24 >> 6) & 1);
                            st.z0(1, (i24 >> 7) & 1);
                        } else {
                            st.z0(2, (i24 >> 7) & 1);
                            st.z0(1, (i24 >> 6) & 1);
                        }
                        st.z0(4, (i24 >> 5) & 1);
                        st.z0(3, (i24 >> 4) & 1);
                        st.z0(5, (i24 >> 3) & 1);
                        break;
                }
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        st.p0(this.f8027m);
        u0.c.f17381m.d(l0.c0.f13064n);
        l0.b0.p0(l0.c0.f13065o);
        y0.g.f18105t.d(this.f8024j);
        u0.c.G.d(this.f8026l);
        u0.c.f17369a.d(this.f8031q);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 148) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            z.k.s(227, 130, 2, iArr[0], iArr[1]);
        } else {
            if (i2 != 1) {
                return;
            }
            z.k.s(227, 131, 1, iArr[0]);
        }
    }
}
