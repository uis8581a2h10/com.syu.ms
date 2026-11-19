package k0;

import android.net.ProxyProperties;
import android.net.dhcp.DhcpPacket;
import android.os.SystemProperties;
import util.log.LogType;

/* JADX INFO: loaded from: classes2.dex */
public class ia extends nt {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static int f6388u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static int f6389v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static int f6390w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static int f6391x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static int f6392y;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6394c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f6395d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{6, 12}, new int[]{7, 2}, new int[]{9, 18}, new int[]{10, 26}, new int[]{11, 3}, new int[]{12, 4}, new int[]{13, 13}, new int[]{14, 18}, new int[]{15, 18}, new int[]{16, 16}, new int[]{17, 2}, new int[]{32, 25}, new int[]{33, 7}, new int[]{34, 8}, new int[]{35, 29}, new int[]{36, 31}, new int[]{37, 30}, new int[]{38, 75}, new int[]{39, 74}, new int[]{40, 54}, new int[]{41, 18}, new int[]{42, 25}, new int[]{43, 55}, new int[]{44, 9}, new int[]{45, 5}, new int[]{46, 3}, new int[]{47, 4}, new int[]{48, 1}, new int[]{49, 6}, new int[]{50, 64}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f6396e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6397f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public o1.g0 f6398g = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f6399h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f6400i = 2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f6401j = 3;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f6402k = 4;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f6403l = 5;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f6404m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Runnable f6405n = new b();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Runnable f6406o = new c();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Runnable f6407p = new d();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f6408q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Runnable f6409r = new e();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f6410s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f6411t = ProxyProperties.LOCAL_EXCL_LIST;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.c0.B();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(ia.this.f6406o);
            ia.this.f6404m = 5;
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ia iaVar = ia.this;
            int i2 = iaVar.f6404m - 1;
            iaVar.f6404m = i2;
            if (i2 <= 0) {
                l0.b0.p0(iaVar.f6406o);
                ia.this.f6404m = 5;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            if (u0.b.f17301a0 == 1) {
                switch (pt.f9195c) {
                    case 7:
                    case 11:
                    case 12:
                    case 13:
                    case 18:
                        z.k.s(227, -125, 2, 34, 1);
                        break;
                    case 8:
                        ia iaVar2 = ia.this;
                        iaVar2.g3(iaVar2.f6398g.b(1, 0), ia.this.f6398g.b(2, 0), ia.this.f6398g.b(3, 0), ia.this.f6398g.b(4, 0), ia.this.f6398g.b(5, 0));
                        break;
                    case 14:
                    case 15:
                    case 16:
                    case 17:
                    case 19:
                        z.k.s(227, -125, 2, 34, 2);
                        break;
                }
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            switch (pt.f9195c) {
                case 7:
                case 9:
                case 14:
                    z.k.s(227, -18, 2, 4, 1);
                    break;
                case 8:
                    z.k.s(227, -18, 2, 4, 4);
                    break;
                case 10:
                case 11:
                case 13:
                case 15:
                case 17:
                case 18:
                case 19:
                    z.k.s(227, -18, 2, 4, 2);
                    break;
                case 12:
                case 16:
                    z.k.s(227, -18, 2, 4, 3);
                    break;
                case 20:
                    z.k.s(227, -18, 2, 4, 4);
                    break;
                case 22:
                    z.k.s(227, -18, 2, 4, 3);
                    break;
                case 23:
                    z.k.s(227, -18, 2, 4, 5);
                    break;
                case 24:
                case 25:
                    z.k.s(227, -18, 2, 4, 6);
                    break;
                case 26:
                    z.k.s(227, -18, 2, 4, 5);
                    break;
            }
        }
    }

    public class e implements Runnable {
        public e() {
        }

        /* JADX WARN: Code duplicated, block: B:22:0x005a  */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            int i2;
            int i3;
            boolean z2 = 1;
            int i4 = 0;
            if (ia.this.f6408q != h0.c.E) {
                a.f.p().t(LogType.CANBUS, "phoneState  ===   " + ia.this.f6408q + "------ DataBt.sPhoneState =  " + h0.c.E);
                ia iaVar = ia.this;
                int i5 = iaVar.f6408q;
                if ((i5 != 5 && i5 != 4 && i5 != 3) || h0.c.E != 2) {
                    if (i5 == 3 && h0.c.E == 5) {
                        i4 = 4;
                    } else if (i5 != 4 || h0.c.E != 5) {
                        switch (h0.c.E) {
                            case 0:
                                i3 = 128;
                                i4 = i3;
                                break;
                            case 1:
                            case 2:
                            case 6:
                                i3 = 129;
                                i4 = i3;
                                break;
                            case 3:
                                i4 = 3;
                                break;
                            case 4:
                                i4 = 1;
                                break;
                            case 5:
                                i4 = 2;
                                break;
                        }
                    } else {
                        i4 = 2;
                    }
                }
                iaVar.f6408q = h0.c.E;
                i2 = i4;
                i4 = 1;
            } else {
                i2 = 0;
            }
            if (ia.this.f6411t.equals(h0.c.f2498h)) {
                z2 = i4;
            } else {
                ia.this.f6411t = h0.c.f2498h;
                if (ia.this.f6411t == null) {
                    ia.this.f6411t = ProxyProperties.LOCAL_EXCL_LIST;
                    z2 = i4;
                }
            }
            a.f.p().t(LogType.CANBUS, "sendCmd  ===   " + z2 + "------ mphoneState =  " + i2);
            if (z2 != 0) {
                if (pt.f9195c != 21) {
                    ia iaVar2 = ia.this;
                    iaVar2.h3(i2, iaVar2.f6411t);
                    return;
                }
                int i6 = h0.c.E;
                if (i6 == 2 || i6 == 3 || i6 == 4 || i6 == 5) {
                    z.k.s(227, 132, 1, 128);
                } else {
                    z.k.s(227, 132, 1, 0);
                }
            }
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void O2(int[] iArr) {
        if (iArr == null || iArr.length < 2) {
            return;
        }
        int i2 = iArr[0];
        a.f.p().t(LogType.CANBUS, "Air codeCmd = " + iArr[0] + "      value = " + iArr[1]);
        int i3 = pt.f9195c;
        if (i3 == 9 || i3 == 10 || i3 == 20 || i3 == 22 || i3 == 23 || i3 == 24 || i3 == 25) {
            if (i2 == 33) {
                if (iArr[1] != 0) {
                    if (pt.f9203g[21] == 0) {
                        a3(11);
                        return;
                    }
                    return;
                } else {
                    if (pt.f9203g[21] != 0) {
                        a3(0);
                        return;
                    }
                    return;
                }
            }
            if (i2 == 34) {
                if (iArr[1] != 0) {
                    if (pt.f9203g[11] == 0) {
                        a3(1);
                        return;
                    }
                    return;
                } else {
                    if (pt.f9203g[11] == 1) {
                        a3(1);
                        return;
                    }
                    return;
                }
            }
            if (i2 == 41) {
                if (iArr[1] != 0) {
                    a3(13);
                    return;
                } else {
                    a3(14);
                    return;
                }
            }
            if (i2 == 42) {
                if (iArr[1] != 0) {
                    a3(15);
                    return;
                } else {
                    a3(16);
                    return;
                }
            }
            if (i2 == 55) {
                if (iArr[1] < 16) {
                    z.k.s(227, -88, 2, 19, 254);
                    return;
                }
                if (iArr[1] >= 16 && iArr[1] <= 32) {
                    z.k.s(227, -88, 2, 19, iArr[1] * 2);
                    return;
                } else {
                    if (iArr[1] > 32) {
                        z.k.s(227, -88, 2, 19, 255);
                        return;
                    }
                    return;
                }
            }
            if (i2 == 56) {
                if (iArr[1] < 16) {
                    z.k.s(227, -88, 2, 20, 254);
                    return;
                }
                if (iArr[1] >= 16 && iArr[1] <= 32) {
                    z.k.s(227, -88, 2, 20, iArr[1] * 2);
                    return;
                } else {
                    if (iArr[1] > 32) {
                        z.k.s(227, -88, 2, 20, 255);
                        return;
                    }
                    return;
                }
            }
            if (i2 != 68) {
                switch (i2) {
                    case 36:
                        if (iArr[1] == 0) {
                            if (pt.f9203g[18] == 1) {
                                a3(6);
                            }
                        } else if (pt.f9203g[18] == 0) {
                            a3(6);
                        }
                        break;
                    case 37:
                        if (iArr[1] == 0) {
                            if (pt.f9203g[16] == 1) {
                                a3(23);
                            }
                        } else if (pt.f9203g[16] == 0) {
                            a3(23);
                        }
                        break;
                    case 38:
                        if (iArr[1] == 0) {
                            if (pt.f9203g[12] == 1) {
                                a3(21);
                            }
                        } else if (pt.f9203g[12] == 0) {
                            a3(21);
                        }
                        break;
                    case 39:
                        if (iArr[1] == -1) {
                            a3(11);
                        } else if (iArr[1] == -2) {
                            a3(12);
                        }
                        break;
                }
                return;
            }
            if (iArr[1] == 1) {
                z.k.s(227, 126, 2, 81, 0);
                return;
            }
            if (iArr[1] == 2) {
                z.k.s(227, 126, 2, 81, 1);
                return;
            }
            if (iArr[1] == 3) {
                z.k.s(227, 126, 2, 82, 0);
                return;
            }
            if (iArr[1] == 4) {
                z.k.s(227, 126, 2, 82, 1);
                return;
            }
            if (iArr[1] == 5) {
                z.k.s(227, 126, 2, 83, 0);
                return;
            }
            if (iArr[1] == 6) {
                z.k.s(227, 126, 2, 83, 1);
                return;
            }
            if (iArr[1] == 7) {
                z.k.s(227, 126, 2, 84, 0);
                return;
            }
            if (iArr[1] == 8) {
                z.k.s(227, 126, 2, 84, 1);
                return;
            }
            if (iArr[1] == 9) {
                z.k.s(227, 126, 2, 80, 0);
                return;
            }
            if (iArr[1] == 10) {
                z.k.s(227, 126, 2, 80, 1);
                return;
            } else if (iArr[1] == 11) {
                z.k.s(227, 126, 2, 85, 0);
                return;
            } else {
                if (iArr[1] == 12) {
                    z.k.s(227, 126, 2, 85, 1);
                    return;
                }
                return;
            }
        }
        if (i2 == 33) {
            if (iArr[1] != 0) {
                if (pt.f9203g[21] == 0) {
                    a3(11);
                    return;
                }
                return;
            } else {
                if (pt.f9203g[21] != 0) {
                    a3(0);
                    return;
                }
                return;
            }
        }
        if (i2 == 34) {
            if (iArr[1] != 0) {
                if (pt.f9203g[11] == 0) {
                    a3(1);
                    return;
                }
                return;
            } else {
                if (pt.f9203g[11] == 1) {
                    a3(1);
                    return;
                }
                return;
            }
        }
        if (i2 == 41) {
            if (iArr[1] != 0) {
                a3(13);
                return;
            } else {
                a3(14);
                return;
            }
        }
        if (i2 == 42) {
            if (iArr[1] != 0) {
                a3(15);
                return;
            } else {
                a3(16);
                return;
            }
        }
        if (i2 == 55) {
            if (iArr[1] < 16) {
                z.k.s(227, -88, 2, 19, 254);
                return;
            }
            if (iArr[1] >= 16 && iArr[1] <= 32) {
                z.k.s(227, -88, 2, 19, iArr[1] * 2);
                return;
            } else {
                if (iArr[1] > 32) {
                    z.k.s(227, -88, 2, 19, 255);
                    return;
                }
                return;
            }
        }
        if (i2 == 56) {
            if (iArr[1] < 16) {
                z.k.s(227, -88, 2, 20, 254);
                return;
            }
            if (iArr[1] >= 16 && iArr[1] <= 32) {
                z.k.s(227, -88, 2, 20, iArr[1] * 2);
                return;
            } else {
                if (iArr[1] > 32) {
                    z.k.s(227, -88, 2, 20, 255);
                    return;
                }
                return;
            }
        }
        if (i2 != 68) {
            switch (i2) {
                case 36:
                    if (iArr[1] == 0) {
                        if (pt.f9203g[18] == 1) {
                            a3(6);
                        }
                    } else if (pt.f9203g[18] == 0) {
                        a3(6);
                    }
                    break;
                case 37:
                    if (iArr[1] == 0) {
                        if (pt.f9203g[16] == 1) {
                            a3(23);
                        }
                    } else if (pt.f9203g[16] == 0) {
                        a3(23);
                    }
                    break;
                case 38:
                    if (iArr[1] == 0) {
                        if (pt.f9203g[12] == 1) {
                            a3(21);
                        }
                    } else if (pt.f9203g[12] == 0) {
                        a3(21);
                    }
                    break;
                case 39:
                    if (iArr[1] == -1) {
                        a3(11);
                    } else if (iArr[1] == -2) {
                        a3(12);
                    }
                    break;
            }
            return;
        }
        if (iArr[1] == 1) {
            z.k.s(227, -17, 4, 125, 2, 2, 1);
            return;
        }
        if (iArr[1] == 2) {
            z.k.s(227, -17, 4, 125, 2, 2, 11);
            return;
        }
        if (iArr[1] == 3) {
            z.k.s(227, -17, 4, 125, 2, 0, 1);
            return;
        }
        if (iArr[1] == 4) {
            z.k.s(227, -17, 4, 125, 2, 0, 11);
            return;
        }
        if (iArr[1] == 5) {
            z.k.s(227, -17, 4, 125, 2, 3, 1);
            return;
        }
        if (iArr[1] == 6) {
            z.k.s(227, -17, 4, 125, 2, 3, 11);
            return;
        }
        if (iArr[1] == 7) {
            z.k.s(227, -17, 4, 125, 2, 1, 1);
            return;
        }
        if (iArr[1] == 8) {
            z.k.s(227, -17, 4, 125, 2, 1, 11);
            return;
        }
        if (iArr[1] == 9) {
            z.k.s(227, -17, 3, 125, 1, 0);
            return;
        }
        if (iArr[1] == 10) {
            z.k.s(227, -17, 3, 125, 1, 1);
        } else if (iArr[1] == 11) {
            z.k.s(227, -17, 4, 125, 2, 16, 1);
        } else if (iArr[1] == 12) {
            z.k.s(227, -17, 4, 125, 2, 16, 11);
        }
    }

    @Override // k0.nt
    public void S2() {
        this.f6398g.a();
        l0.b0.b(this.f6396e);
        w0.e.f17810a.a(this.f6396e, 1);
        u0.c.f17369a.a(this.f6396e, 1);
        u0.c.f17387s.a(this.f6396e, 1);
        u0.c.f17388t.a(this.f6396e, 1);
        h0.d.f2525c.a(this.f6409r, 1);
        h0.d.f2523a.a(this.f6409r, 1);
        st.A(this.f6407p);
        o1.y yVar = u0.c.f17381m;
        yVar.a(this.f6405n, 1);
        switch (pt.f9195c) {
            case 3:
            case 6:
                ot otVar = this.f8513a;
                otVar.f8824a = new String[]{"com.syu.canbus"};
                otVar.f8828e = 1;
                otVar.f8829f = 0;
                otVar.f8830g = 0;
                otVar.f8838o = 0;
                break;
            case 4:
            case 5:
            case 23:
            default:
                ot otVar2 = this.f8513a;
                otVar2.f8824a = null;
                otVar2.f8828e = 1;
                otVar2.f8829f = 0;
                otVar2.f8830g = 0;
                otVar2.f8838o = 0;
                break;
            case 7:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 22:
            case 24:
            case 25:
                ot otVar3 = this.f8513a;
                otVar3.f8824a = new String[]{"com.syu.canbus"};
                otVar3.f8828e = 1;
                otVar3.f8832i = 1;
                otVar3.f8829f = 1;
                otVar3.f8830g = 0;
                otVar3.f8838o = 0;
                break;
            case 8:
            case 26:
                ot otVar4 = this.f8513a;
                otVar4.f8824a = new String[]{"com.syu.canbus"};
                otVar4.f8828e = 1;
                otVar4.f8832i = 0;
                otVar4.f8829f = 1;
                otVar4.f8830g = 0;
                otVar4.f8838o = 0;
                break;
            case 21:
                ot otVar5 = this.f8513a;
                otVar5.f8824a = new String[]{"com.syu.canbus"};
                otVar5.f8828e = 1;
                otVar5.f8832i = 1;
                otVar5.f8829f = 1;
                otVar5.f8830g = 0;
                otVar5.f8838o = 0;
                yVar.a(this.f6409r, 1);
                break;
        }
        this.f8513a.f8836m = new int[]{33, 34, 35, 36, 37, 38, 39, 41, 42, 68, 67, 55, 56};
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 == 32) {
            int i7 = i2 + 2;
            st.z0(58, (bArr[i7] >> 7) & 1);
            st.z0(11, (bArr[i7] >> 6) & 1);
            st.z0(12, (bArr[i7] >> 4) & 3);
            st.z0(13, (bArr[i7] >> 3) & 1);
            st.z0(14, (bArr[i7] >> 2) & 1);
            st.z0(16, (bArr[i7] >> 1) & 1);
            st.z0(53, (bArr[i7] >> 0) & 1);
            int i8 = bArr[i2 + 3] & 255;
            if (i8 == 1) {
                i4 = 0;
                i5 = 0;
                i6 = 1;
            } else if (i8 != 2) {
                if (i8 == 3) {
                    i4 = 0;
                    i6 = 1;
                } else if (i8 == 4) {
                    i6 = 0;
                    i4 = 1;
                    i5 = 1;
                } else if (i8 != 5) {
                    i4 = 0;
                    i6 = 0;
                } else {
                    i6 = 0;
                    i5 = 0;
                    i4 = 1;
                }
                i5 = i6;
            } else {
                i4 = 0;
                i6 = 0;
                i5 = 1;
            }
            st.z0(18, i4);
            st.z0(19, i6);
            st.z0(20, i5);
            int i9 = i2 + 4;
            st.z0(21, bArr[i9] & DhcpPacket.DHCP_DOMAIN_NAME);
            st.z0(29, (bArr[i9] >> 4) & 15);
            int i10 = i2 + 5;
            int i11 = bArr[i10] & 255;
            int i12 = i2 + 6;
            int i13 = bArr[i12] & 255;
            if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                i11 = bArr[i12] & 255;
                i13 = bArr[i10] & 255;
            }
            int i14 = pt.f9191a;
            if (i14 == 1573174 || i14 == 1638710) {
                st.z0(27, i11);
                st.z0(28, i13);
                return;
            }
            if (i11 == 0) {
                st.z0(27, -1);
            } else if (i11 == 254) {
                st.z0(27, -2);
            } else if (i11 == 255) {
                st.z0(27, -3);
            } else if (pt.f9195c == 21) {
                st.z0(27, i11 - 160);
            } else {
                st.z0(27, i11);
            }
            if (i13 == 0) {
                st.z0(28, -1);
                return;
            }
            if (i13 == 254) {
                st.z0(28, -2);
                return;
            }
            if (i13 == 255) {
                st.z0(28, -3);
                return;
            }
            int i15 = pt.f9195c;
            if (i15 == 21 || i15 == 26) {
                st.z0(28, i13 - 160);
                return;
            } else {
                st.z0(28, i13);
                return;
            }
        }
        if (b2 == 33) {
            if (pt.a()) {
                byte b3 = bArr[i2 + 2];
                byte b4 = bArr[i2 + 3];
                this.f6394c = b3 & 255;
                int i16 = 0;
                while (true) {
                    iArr = this.f6395d;
                    if (i16 >= iArr.length) {
                        break;
                    }
                    int i17 = this.f6394c;
                    if (i17 == iArr[i16][0]) {
                        if (i17 == 0) {
                            break;
                        }
                        this.f6393b = i16;
                        break;
                    }
                    i16++;
                }
                int i18 = this.f6394c;
                if (i18 == 14) {
                    if ((b4 & 255) == 1) {
                        int i19 = h0.c.E;
                        if (i19 == 3 || i19 == 4 || i19 == 5) {
                            l0.b0.l0(26, 0);
                            l0.b0.l0(26, 1);
                            return;
                        } else {
                            l0.b0.l0(18, 0);
                            l0.b0.l0(18, 1);
                            return;
                        }
                    }
                    return;
                }
                if (i18 == 15) {
                    if ((b4 & 255) == 1) {
                        int i20 = h0.c.E;
                        if (i20 != 3) {
                            if (i20 == 4) {
                                l0.b0.l0(18, 0);
                                l0.b0.l0(18, 1);
                                return;
                            } else if (i20 != 5) {
                                l0.b0.l0(13, 0);
                                l0.b0.l0(13, 1);
                                return;
                            }
                        }
                        l0.b0.l0(26, 0);
                        l0.b0.l0(26, 1);
                        return;
                    }
                    return;
                }
                if (i18 == 33) {
                    for (int i21 = 0; i21 < (b4 & 255); i21++) {
                        l0.b0.l0(7, 0);
                    }
                    l0.b0.l0(7, 1);
                    return;
                }
                if (i18 == 34) {
                    for (int i22 = 0; i22 < (b4 & 255); i22++) {
                        l0.b0.l0(8, 0);
                    }
                    l0.b0.l0(8, 1);
                    return;
                }
                if (i18 == 36) {
                    for (int i23 = 0; i23 < (b4 & 255); i23++) {
                        l0.b0.l0(31, 0);
                    }
                    l0.b0.l0(31, 1);
                    return;
                }
                if (i18 == 37) {
                    for (int i24 = 0; i24 < (b4 & 255); i24++) {
                        l0.b0.l0(30, 0);
                    }
                    l0.b0.l0(30, 1);
                    return;
                }
                int i25 = b4 & 255;
                if (i25 == 1) {
                    if (i16 < iArr.length) {
                        l0.b0.l0(iArr[i16][1], 0);
                        return;
                    }
                    return;
                } else {
                    if (i25 == 0) {
                        int i26 = this.f6393b;
                        if (i26 < iArr.length && i26 != 255) {
                            l0.b0.l0(iArr[i26][1], 1);
                        }
                        this.f6393b = 255;
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (b2 == 48) {
            if (this.f6397f) {
                return;
            }
            st.i(bArr[i2 + 2], bArr[i2 + 3], true, 8600);
            return;
        }
        if (b2 == 64) {
            st.z0(168, bArr[i2 + 2] & 255);
            st.z0(169, bArr[i2 + 3] & 255);
            st.z0(170, bArr[i2 + 4] & 255);
            st.z0(171, bArr[i2 + 5] & 255);
            st.z0(172, bArr[i2 + 6] & 255);
            st.z0(173, bArr[i2 + 7] & 255);
            st.z0(174, bArr[i2 + 8] & 255);
            st.z0(175, bArr[i2 + 9] & 255);
            return;
        }
        if (b2 == 125) {
            int i27 = bArr[i2 + 2] & 255;
            if (i27 == 1) {
                if (SystemProperties.getInt("persist.fyt.leftrightlighttype", 0) == 0) {
                    int i28 = i2 + 3;
                    l0.c0.b((bArr[i28] >> 3) & 1, (bArr[i28] >> 4) & 1, 0);
                    return;
                } else {
                    int i29 = i2 + 3;
                    l0.c0.a((bArr[i29] >> 3) & 1, (bArr[i29] >> 4) & 1, 0);
                    return;
                }
            }
            if (i27 == 3) {
                int i30 = ((bArr[i2 + 3] & 255) | ((bArr[i2 + 4] << 8) & 65280)) / 100;
                st.z0(1031, i30);
                o1.x.C(pt.f9201f, 1049, new int[]{1, i30}, null, null);
                return;
            }
            if (i27 != 5) {
                if (i27 != 8) {
                    return;
                }
                st.i(bArr[i2 + 3], bArr[i2 + 4], true, 540);
                this.f6397f = true;
                return;
            }
            int i31 = bArr[i2 + 3] & 255;
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(2, (i31 >> 6) & 1);
                st.z0(1, (i31 >> 7) & 1);
            } else {
                st.z0(2, (i31 >> 7) & 1);
                st.z0(1, (i31 >> 6) & 1);
            }
            st.z0(4, (i31 >> 5) & 1);
            st.z0(3, (i31 >> 4) & 1);
            st.z0(5, (i31 >> 3) & 1);
            st.z0(0, (i31 >> 2) & 1);
            return;
        }
        if (b2 == 127) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 != 82) {
            if (b2 == 83) {
                st.z0(167, bArr[i2 + 2] & 255);
                return;
            }
            switch (b2) {
                case 38:
                    u0.d.R2(l0.c0.F0(bArr[i2 + 2] & 255));
                    u0.d.S2(l0.c0.F0(bArr[i2 + 3] & 255));
                    u0.d.T2(l0.c0.F0(bArr[i2 + 4] & 255));
                    u0.d.U2(l0.c0.F0(bArr[i2 + 5] & 255));
                    break;
                case 39:
                    int i32 = i2 + 2;
                    int i33 = bArr[i32] & 255;
                    int i34 = i2 + 3;
                    int i35 = bArr[i34] & 255;
                    int i36 = i2 + 4;
                    int i37 = bArr[i36] & 255;
                    int i38 = i2 + 5;
                    int i39 = bArr[i38] & 255;
                    if (i33 == 0 && i35 == 0 && i37 == 0 && i39 == 0) {
                        u0.d.C2(0);
                    } else if ((l0.c0.f13057g != i33 || l0.c0.f13058h != i35 || l0.c0.f13059i != i37 || l0.c0.f13060j != i39) && u0.b.f17342o == 0) {
                        u0.d.C2(1);
                        l0.c0.f13061k = 4;
                        l0.b0.b(l0.c0.f13062l);
                    }
                    l0.c0.f13057g = i33;
                    l0.c0.f13058h = i35;
                    l0.c0.f13059i = i37;
                    l0.c0.f13060j = i39;
                    u0.d.D2(l0.c0.F0(bArr[i32] & 255));
                    u0.d.E2(l0.c0.F0(bArr[i34] & 255));
                    u0.d.F2(l0.c0.F0(bArr[i36] & 255));
                    u0.d.G2(l0.c0.F0(bArr[i38] & 255));
                    break;
                case 40:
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
                    break;
            }
            return;
        }
        int i40 = i2 + 2;
        if (bArr[i40] == 1) {
            st.z0(98, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 2) {
            st.z0(99, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 3) {
            st.z0(100, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 4) {
            st.z0(101, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 5) {
            st.z0(102, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 6) {
            st.z0(103, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 7) {
            st.z0(104, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 8) {
            st.z0(105, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 9) {
            st.z0(106, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 10) {
            st.z0(107, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 11) {
            st.z0(108, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 12) {
            st.z0(109, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 13) {
            st.z0(110, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 14) {
            st.z0(111, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 15) {
            st.z0(112, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 16) {
            st.z0(113, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 17) {
            st.z0(114, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 18) {
            st.z0(115, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 19) {
            st.z0(116, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 20) {
            st.z0(117, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 21) {
            st.z0(118, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 22) {
            st.z0(119, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 23) {
            st.z0(120, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 24) {
            st.z0(121, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 25) {
            st.z0(122, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 26) {
            st.z0(123, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 27) {
            st.z0(124, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 28) {
            st.z0(125, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 29) {
            st.z0(126, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 30) {
            st.z0(127, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 31) {
            st.z0(128, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 32) {
            st.z0(129, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 33) {
            st.z0(130, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 34) {
            st.z0(131, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 35) {
            st.z0(141, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 36) {
            st.z0(142, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 37) {
            st.z0(143, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 38) {
            st.z0(144, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 39) {
            st.z0(145, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 40) {
            st.z0(146, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 41) {
            st.z0(147, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 42) {
            st.z0(148, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 43) {
            st.z0(149, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 44) {
            st.z0(150, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 45) {
            st.z0(158, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 46) {
            st.z0(159, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 47) {
            st.z0(160, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 48) {
            int i41 = i2 + 3;
            st.z0(161, bArr[i41]);
            st.z0(132, bArr[i41]);
            return;
        }
        if (bArr[i40] == 49) {
            int i42 = i2 + 3;
            st.z0(162, bArr[i42]);
            st.z0(133, bArr[i42]);
            return;
        }
        if (bArr[i40] == 50) {
            int i43 = i2 + 3;
            st.z0(163, bArr[i43]);
            st.z0(134, bArr[i43]);
            return;
        }
        if (bArr[i40] == 51) {
            int i44 = i2 + 3;
            st.z0(164, bArr[i44]);
            st.z0(135, bArr[i44]);
            return;
        }
        if (bArr[i40] == 52) {
            int i45 = i2 + 3;
            st.z0(165, bArr[i45]);
            st.z0(136, bArr[i45]);
            return;
        }
        if (bArr[i40] == 53) {
            int i46 = i2 + 3;
            st.z0(166, bArr[i46]);
            st.z0(138, bArr[i46]);
            return;
        }
        if (bArr[i40] == 54) {
            st.z0(139, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 55) {
            st.z0(140, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 56) {
            st.z0(156, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 57) {
            st.z0(157, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 58) {
            st.z0(176, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 59) {
            st.z0(177, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 60) {
            st.z0(178, bArr[i2 + 3]);
            return;
        }
        if (bArr[i40] == 61) {
            st.z0(179, bArr[i2 + 3]);
        } else if (bArr[i40] == 62) {
            st.z0(180, bArr[i2 + 3]);
        } else if (bArr[i40] == 63) {
            st.z0(181, bArr[i2 + 3]);
        }
    }

    @Override // k0.nt
    public void W2() {
        this.f6398g.j();
        l0.b0.p0(this.f6396e);
        w0.e.f17810a.d(this.f6396e);
        u0.c.f17369a.d(this.f6396e);
        u0.c.f17387s.d(this.f6396e);
        u0.c.f17388t.d(this.f6396e);
        h0.d.f2525c.d(this.f6409r);
        h0.d.f2523a.d(this.f6409r);
        st.r0(this.f6407p);
        o1.y yVar = u0.c.f17381m;
        yVar.d(this.f6405n);
        l0.b0.p0(this.f6406o);
        yVar.d(this.f6409r);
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
            z.k.s(227, 131, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 1) {
            z.k.s(227, 168, 2, iArr[0], iArr[1]);
        } else if (i2 == 2) {
            g3(iArr[0], iArr[1], iArr[2], iArr[3], iArr[4]);
        } else {
            if (i2 != 3) {
                return;
            }
            z.k.s(227, 169, 2, iArr[0], iArr[1]);
        }
    }

    public final void a3(int i2) {
        z.k.s(227, 168, 2, i2, 1);
        a.i.a0(200L);
        z.k.s(227, 168, 2, i2, 0);
    }

    public final void g3(int i2, int i3, int i4, int i5, int i6) {
        st.z0(151, i2);
        st.z0(152, i3);
        st.z0(153, i4);
        st.z0(154, i5);
        st.z0(155, i6);
        f6388u = i2;
        f6389v = i3;
        f6390w = i4;
        f6391x = i5;
        f6392y = i6;
        int iB = this.f6398g.b(1, 0);
        int i7 = f6388u;
        if (iB != i7) {
            this.f6398g.g(1, i7);
        }
        int iB2 = this.f6398g.b(2, 0);
        int i8 = f6389v;
        if (iB2 != i8) {
            this.f6398g.g(2, i8);
        }
        int iB3 = this.f6398g.b(3, 0);
        int i9 = f6390w;
        if (iB3 != i9) {
            this.f6398g.g(3, i9);
        }
        int iB4 = this.f6398g.b(4, 0);
        int i10 = f6391x;
        if (iB4 != i10) {
            this.f6398g.g(4, i10);
        }
        int iB5 = this.f6398g.b(5, 0);
        int i11 = f6392y;
        if (iB5 != i11) {
            this.f6398g.g(5, i11);
        }
        z.k.s(227, 208, 5, i2, i3, i4, i5, i6);
    }

    public final void h3(int i2, String str) {
        if (str == null) {
            return;
        }
        char[] charArray = str.toCharArray();
        int[] iArr = (i2 == 129 || i2 == 128) ? new int[8] : new int[charArray.length + 8];
        iArr[0] = -29;
        iArr[1] = -64;
        iArr[2] = 5;
        iArr[3] = 5;
        iArr[4] = (byte) i2;
        iArr[5] = 18;
        if (charArray.length > 0) {
            iArr[6] = 0;
            iArr[7] = 0;
            if (i2 != 129 && i2 != 128) {
                iArr[6] = 2;
                iArr[7] = charArray.length;
                iArr[2] = charArray.length + 5;
                for (int i3 = 0; i3 < str.length(); i3++) {
                    iArr[8 + i3] = charArray[i3];
                }
            }
        }
        z.k.s(iArr);
    }
}
