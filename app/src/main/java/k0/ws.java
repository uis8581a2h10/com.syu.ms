package k0;

import android.net.dhcp.DhcpPacket;
import android.os.SystemProperties;

/* JADX INFO: loaded from: classes2.dex */
public class ws extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11862c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f11863d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 3}, new int[]{4, 4}, new int[]{5, 2}, new int[]{6, 13}, new int[]{7, 12}, new int[]{8, 34}, new int[]{9, 35}, new int[]{10, 32}, new int[]{11, 33}, new int[]{12, 29}, new int[]{65, 6}, new int[]{68, 1}, new int[]{73, 5}, new int[]{80, 8}, new int[]{81, 7}, new int[]{82, 30}, new int[]{83, 31}, new int[]{84, 8}, new int[]{85, 7}, new int[]{86, 30}, new int[]{87, 31}, new int[]{88, 18}, new int[]{89, 24}, new int[]{90, 54}, new int[]{91, 2}, new int[]{92, 16}, new int[]{93, 5}, new int[]{94, 0}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11864e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f11865f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11866g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f11867h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f11868i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Runnable f11869j = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f11870k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Runnable f11871l = new b();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Runnable f11872m = new c();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.D != 13) {
                z.k.s(227, 136, 1, 1);
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(ws.this.f11872m);
            ws.this.f11870k = 5;
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ws wsVar = ws.this;
            int i2 = wsVar.f11870k - 1;
            wsVar.f11870k = i2;
            if (i2 <= 0) {
                l0.b0.p0(wsVar.f11872m);
                ws.this.f11870k = 6;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            if (u0.b.f17301a0 == 1) {
                z.k.s(227, 144, 2, 48, 0);
                switch (pt.f9191a) {
                    case 6029768:
                        z.k.s(227, 132, 1, 0);
                        break;
                    case 6095304:
                        z.k.s(227, 132, 1, 1);
                        break;
                    case 6160840:
                        z.k.s(227, 132, 1, 2);
                        break;
                    case 6226376:
                        z.k.s(227, 132, 1, 3);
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
        u0.c.f17381m.a(this.f11871l, 1);
        u0.c.f17369a.a(this.f11869j, 1);
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8832i = 0;
        otVar.f8835l = 1;
        otVar.f8825b = 0;
        otVar.f8826c = 0;
        otVar.f8827d = 0;
        otVar.f8838o = 0;
        otVar.f8831h = 0;
        otVar.f8839p = 0;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int i4;
        int i5;
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 == 38) {
            st.i(bArr[i2 + 2], bArr[i2 + 3], false, 10624);
        }
        if (b2 == 39) {
            int i6 = bArr[i2 + 2] & 255;
            if (i6 == 0) {
                u0.d.A3(0);
                return;
            }
            u0.d.B3(bArr[i2 + 3] == 1 ? (((((i6 & 128) != 0 ? 1320 - ((256 - i6) * 18) : (i6 * 18) + 1320) / 10) * 10) | 268435456) & (-1) : (i6 & 128) != 0 ? 1000 - ((256 - i6) * 10) : ((i6 & 255) * 10) + 1000);
            return;
        }
        if (b2 == 69) {
            int i7 = i2 + 2;
            int i8 = bArr[i7] & 255;
            if (i8 == 0) {
                st.z0(40, -2);
            } else if (i8 == 254) {
                st.z0(40, -3);
            } else if (i8 == 255) {
                st.z0(40, -1);
            } else if (pt.f9203g[37] == 1) {
                st.z0(40, bArr[i7] * 10);
            } else {
                st.z0(40, bArr[i7] * 5);
            }
            int i9 = i2 + 3;
            st.z0(44, (bArr[i9] >> 4) & 15);
            int i10 = bArr[i9] & DhcpPacket.DHCP_DOMAIN_NAME;
            if (i10 != 2) {
                if (i10 == 3) {
                    i5 = 1;
                } else if (i10 != 4) {
                    i5 = 0;
                } else {
                    i5 = 0;
                    i4 = 1;
                }
                i4 = i5;
            } else {
                i4 = 0;
                i5 = 1;
            }
            st.z0(46, i5);
            st.z0(47, i4);
            int i11 = i2 + 4;
            st.z0(42, (bArr[i11] >> 7) & 1);
            st.z0(67, (bArr[i11] >> 6) & 1);
            return;
        }
        switch (b2) {
            case 32:
                byte b3 = bArr[i2 + 2];
                byte b4 = bArr[i2 + 3];
                this.f11862c = b3 & 255;
                int i12 = 0;
                while (true) {
                    iArr = this.f11863d;
                    if (i12 < iArr.length) {
                        int i13 = this.f11862c;
                        if (i13 != iArr[i12][0]) {
                            i12++;
                        } else if (i13 != 0) {
                            this.f11861b = i12;
                        }
                    }
                }
                int i14 = this.f11862c;
                if (i14 == 6) {
                    if ((b4 & 255) == 1) {
                        int i15 = h0.c.E;
                        if (i15 == 3 || i15 == 4 || i15 == 5) {
                            l0.b0.l0(18, 0);
                            l0.b0.l0(18, 1);
                        } else if (u0.i.l3().r3()) {
                            l0.b0.l0(18, 0);
                            l0.b0.l0(18, 1);
                        } else {
                            l0.b0.l0(13, 0);
                            l0.b0.l0(13, 1);
                        }
                    }
                    break;
                } else if (i14 == 7) {
                    if ((b4 & 255) == 1) {
                        int i16 = h0.c.E;
                        if (i16 == 3 || i16 == 4 || i16 == 5) {
                            l0.b0.l0(26, 0);
                            l0.b0.l0(26, 1);
                        } else if (u0.i.l3().r3()) {
                            l0.b0.l0(26, 0);
                            l0.b0.l0(26, 1);
                        } else {
                            l0.b0.l0(12, 0);
                            l0.b0.l0(12, 1);
                        }
                    }
                    break;
                } else {
                    switch (i14) {
                        case 80:
                            for (int i17 = 0; i17 < (b4 & 255); i17++) {
                                l0.b0.l0(8, 0);
                            }
                            l0.b0.l0(8, 1);
                            break;
                        case 81:
                            for (int i18 = 0; i18 < (b4 & 255); i18++) {
                                l0.b0.l0(7, 0);
                            }
                            l0.b0.l0(7, 1);
                            break;
                        case 82:
                            for (int i19 = 0; i19 < (b4 & 255); i19++) {
                                l0.b0.l0(30, 0);
                            }
                            l0.b0.l0(30, 1);
                            break;
                        case 83:
                            for (int i20 = 0; i20 < (b4 & 255); i20++) {
                                l0.b0.l0(31, 0);
                            }
                            l0.b0.l0(31, 1);
                            break;
                        default:
                            int i21 = b4 & 255;
                            if (i21 != 0) {
                                if (i12 < iArr.length) {
                                    l0.b0.l0(iArr[i12][1], 0);
                                }
                            } else if (i21 == 0) {
                                int i22 = this.f11861b;
                                if (i22 < iArr.length && i22 != 255) {
                                    l0.b0.l0(iArr[i22][1], 1);
                                }
                                this.f11861b = 255;
                            }
                            break;
                    }
                }
                break;
            case 33:
                int i23 = bArr[i2 + 2] & 255;
                int i24 = bArr[i2 + 3] & 255;
                int i25 = i2 + 4;
                int i26 = bArr[i25] & 255;
                int i27 = i2 + 5;
                int i28 = bArr[i27] & 255;
                int i29 = i2 + 6;
                int i30 = bArr[i29] & 255;
                st.z0(10, (i23 >> 7) & 1);
                st.z0(11, (i23 >> 6) & 1);
                st.z0(12, (i23 >> 5) & 1);
                st.z0(16, (i23 >> 4) & 1);
                st.z0(65, (i23 >> 3) & 1);
                st.z0(54, (i23 >> 2) & 1);
                st.z0(62, (i23 >> 1) & 1);
                st.z0(52, (i23 >> 0) & 1);
                st.z0(18, (i24 >> 7) & 1);
                st.z0(19, (i24 >> 6) & 1);
                st.z0(20, (i24 >> 5) & 1);
                st.z0(21, (i24 >> 0) & 15);
                int i31 = i2 + 8;
                st.z0(37, (bArr[i31] >> 7) & 1);
                int i32 = (bArr[i31] >> 7) & 1;
                if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                    i26 = bArr[i27] & 255;
                    i28 = bArr[i25] & 255;
                }
                if (i26 == 0) {
                    st.z0(27, -2);
                } else if (i26 == 255) {
                    st.z0(27, -3);
                } else if (i32 == 1) {
                    st.z0(27, i26 * 10);
                } else {
                    st.z0(27, i26 * 5);
                }
                if (i30 == 0) {
                    st.z0(28, -2);
                } else if (i30 == 255) {
                    st.z0(28, -3);
                } else if (i32 == 1) {
                    st.z0(28, i28 * 10);
                } else {
                    st.z0(28, i28 * 5);
                }
                st.z0(29, (bArr[i29] >> 6) & 3);
                st.z0(30, (bArr[i29] >> 4) & 3);
                st.z0(93, (bArr[i29] >> 2) & 3);
                st.z0(94, (bArr[i29] >> 0) & 3);
                int i33 = i2 + 7;
                st.z0(31, (bArr[i33] >> 4) & 15);
                st.z0(32, (bArr[i33] >> 0) & 15);
                st.z0(13, (bArr[i31] >> 2) & 1);
                st.z0(80, (bArr[i31] >> 1) & 1);
                st.z0(33, (bArr[i31] >> 0) & 1);
                break;
            case 34:
                u0.d.R2(l0.c0.L0(bArr[i2 + 6] & 255));
                u0.d.S2(l0.c0.L0(bArr[i2 + 7] & 255));
                u0.d.T2(l0.c0.L0(bArr[i2 + 8] & 255));
                u0.d.U2(l0.c0.L0(bArr[i2 + 9] & 255));
                break;
            case 35:
                int i34 = i2 + 2;
                int i35 = bArr[i34] & 255;
                int i36 = i2 + 3;
                int i37 = bArr[i36] & 255;
                int i38 = i2 + 4;
                int i39 = bArr[i38] & 255;
                int i40 = i2 + 5;
                int i41 = bArr[i40] & 255;
                if (l0.c0.f13057g != i35 || l0.c0.f13058h != i37 || l0.c0.f13059i != i39 || l0.c0.f13060j != i41) {
                    if (i35 != 0 || i37 != 0 || i39 != 0 || i41 != 0) {
                        u0.d.C2(1);
                    } else if (u0.b.f17345p == 1) {
                        l0.c0.f13061k = 2;
                        l0.b0.b(l0.c0.f13062l);
                    }
                }
                l0.c0.f13057g = i35;
                l0.c0.f13058h = i37;
                l0.c0.f13059i = i39;
                l0.c0.f13060j = i41;
                u0.d.D2(l0.c0.L0(bArr[i34] & 255));
                u0.d.E2(l0.c0.L0(bArr[i36] & 255));
                u0.d.F2(l0.c0.L0(bArr[i38] & 255));
                u0.d.G2(l0.c0.L0(bArr[i40] & 255));
                break;
            case 36:
                int i42 = bArr[i2 + 2] & 255;
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(2, (i42 >> 6) & 1);
                    st.z0(1, (i42 >> 7) & 1);
                } else {
                    st.z0(2, (i42 >> 7) & 1);
                    st.z0(1, (i42 >> 6) & 1);
                }
                st.z0(4, (i42 >> 5) & 1);
                st.z0(3, (i42 >> 4) & 1);
                st.z0(5, (i42 >> 3) & 1);
                st.z0(0, (i42 >> 2) & 1);
                int i43 = i2 + 3;
                if (this.f11864e != ((bArr[i43] >> 0) & 1)) {
                    int i44 = (bArr[i43] >> 0) & 1;
                    this.f11864e = i44;
                    if (u0.b.f17352r0 == 0) {
                        if (i44 == 1) {
                            if (!o1.u.a0()) {
                                st.z0(98, 1);
                                this.f11865f = true;
                                SystemProperties.set("persist.lesc.video.ignore", "true");
                                a.i.a0(200L);
                                o1.u.z();
                                float f2 = y0.f.f18080x == 0 ? ((y0.f.f18032c * y0.f.R) / y0.f.S) + 0.5f : 0.0f;
                                this.f11868i = y0.f.f18032c;
                                y0.h.t0((int) f2);
                            }
                            u0.d.C2(0);
                        } else if (i44 == 0) {
                            if (this.f11865f && o1.u.a0()) {
                                y0.h.t0(this.f11868i);
                                st.z0(98, 0);
                                a.i.a0(350L);
                                SystemProperties.set("persist.lesc.video.ignore", "false");
                                if (SystemProperties.getBoolean("persist.fyt.fy_radartofront", false)) {
                                    o1.u.f("com.syu.frontvideo");
                                }
                            }
                            this.f11865f = false;
                        }
                    }
                }
                break;
            default:
                switch (b2) {
                    case 48:
                        st.M(new String(bArr, i2 + 2, i3 - 2));
                        break;
                    case 49:
                        int i45 = i2 + 6;
                        l0.c0.a((bArr[i45] >> 6) & 1, (bArr[i45] >> 7) & 1, (bArr[i45] >> 5) & 1);
                        break;
                    case 50:
                        int i46 = i2 + 2;
                        if (this.f11866g != ((bArr[i46] >> 7) & 1)) {
                            int i47 = (bArr[i46] >> 7) & 1;
                            this.f11866g = i47;
                            if (i47 == 1) {
                                if (!o1.u.a0()) {
                                    this.f11867h = true;
                                    o1.u.z();
                                }
                                u0.d.C2(0);
                            } else if (i47 == 0) {
                                if (this.f11867h && o1.u.a0()) {
                                    l0.b0.l0(6, 0);
                                    l0.b0.l0(6, 1);
                                }
                                this.f11867h = false;
                            }
                        }
                        break;
                }
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f11871l);
        l0.b0.p0(this.f11872m);
        u0.c.f17369a.d(this.f11869j);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 99) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        switch (i2) {
            case 0:
                if (st.m0(iArr, 2)) {
                    z.k.s(227, 130, 2, iArr[0], iArr[1]);
                }
                break;
            case 1:
                if (st.m0(iArr, 2)) {
                    z.k.s(227, 131, 2, iArr[0], iArr[1]);
                }
                break;
            case 2:
                if (st.m0(iArr, 5)) {
                    z.k.s(227, 133, 5, iArr[0], iArr[1], iArr[2], iArr[3], iArr[4]);
                }
                break;
            case 3:
                if (st.m0(iArr, 1)) {
                    z.k.s(227, 134, 1, iArr[0]);
                }
                break;
            case 4:
                if (st.m0(iArr, 1)) {
                    z.k.s(227, 136, 1, iArr[0]);
                }
                break;
            case 5:
                if (st.m0(iArr, 1)) {
                    z.k.s(227, 137, 1, iArr[0]);
                }
                break;
            case 6:
                if (st.m0(iArr, 1) && pt.U == 1) {
                    o1.x.x(pt.f9201f, 1001, iArr[0]);
                    break;
                }
                break;
        }
    }
}
