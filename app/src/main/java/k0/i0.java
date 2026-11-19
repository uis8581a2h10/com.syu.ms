package k0;

import android.net.ProxyProperties;
import android.os.SystemProperties;
import android.text.Spanned;
import android.text.format.Time;

/* JADX INFO: loaded from: classes2.dex */
public class i0 extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6283c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f6284d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 3}, new int[]{4, 4}, new int[]{5, 18}, new int[]{6, 12}, new int[]{7, 2}, new int[]{8, 29}, new int[]{9, 18}, new int[]{10, 26}, new int[]{11, 74}, new int[]{12, 54}, new int[]{13, 1}, new int[]{14, 5}, new int[]{15, 6}, new int[]{16, 13}, new int[]{17, 21}, new int[]{18, 13}, new int[]{19, 25}, new int[]{128, 0}, new int[]{240, 29}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f6285e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6286f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f6287g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f6288h = ProxyProperties.LOCAL_EXCL_LIST;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f6289i = 0.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f6290j = 255;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f6291k = 255;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Runnable f6292l = new b();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Runnable f6293m = new c();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public byte f6294n = 5;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Runnable f6295o = new d();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Runnable f6296p = new e();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Runnable f6297q = new f();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2;
            int i3;
            boolean z2;
            int i4 = h0.c.E;
            boolean z3 = true;
            boolean z4 = i4 == 5 || i4 == 3 || i4 == 4;
            switch (i4) {
                case 1:
                case 2:
                case 6:
                    i2 = 0;
                    i3 = 1;
                    break;
                case 3:
                    i3 = 1;
                    i2 = 2;
                    break;
                case 4:
                    i2 = 1;
                    i3 = i2;
                    break;
                case 5:
                    i2 = 4;
                    i3 = 1;
                    break;
                default:
                    i2 = 0;
                    i3 = i2;
                    break;
            }
            if (i0.this.f6286f != i2) {
                i0.this.f6286f = i2;
                z.k.s(227, 197, 2, 0, i2 | (i3 << 4));
                z2 = true;
            } else {
                z2 = false;
            }
            if (i0.this.f6288h.equals(h0.c.f2498h)) {
                z3 = z2;
            } else {
                i0.this.f6288h = h0.c.f2498h;
                if (i0.this.f6288h == null) {
                    i0.this.f6288h = ProxyProperties.LOCAL_EXCL_LIST;
                    z3 = z2;
                }
            }
            if (!z3 || i0.this.f6287g == z4) {
                return;
            }
            i0.this.f6287g = z4;
            i0.this.f6286f = 0;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i0.this.f6289i = u0.b.f17354s0;
            if ((i0.this.f6289i <= 22.5d && i0.this.f6289i >= 0.0f) || (i0.this.f6289i >= 337.5d && i0.this.f6289i <= 360.0f)) {
                i0.this.f6291k = 0;
            } else if (i0.this.f6289i > 22.5d && i0.this.f6289i < 67.5d) {
                i0.this.f6291k = 1;
            } else if (i0.this.f6289i >= 67.5d && i0.this.f6289i <= 112.5d) {
                i0.this.f6291k = 2;
            } else if (i0.this.f6289i > 112.5d && i0.this.f6289i < 157.5d) {
                i0.this.f6291k = 3;
            } else if (i0.this.f6289i >= 157.5d && i0.this.f6289i <= 202.5d) {
                i0.this.f6291k = 4;
            } else if (i0.this.f6289i > 202.5d && i0.this.f6289i < 247.5d) {
                i0.this.f6291k = 5;
            } else if (i0.this.f6289i >= 247.5d && i0.this.f6289i <= 292.5d) {
                i0.this.f6291k = 6;
            } else if (i0.this.f6289i <= 292.5d || i0.this.f6289i >= 337.5d) {
                i0.this.f6291k = 0;
            } else {
                i0.this.f6291k = 7;
            }
            if (i0.this.f6291k != i0.this.f6290j) {
                z.k.s(227, 148, 2, i0.this.f6291k, 0);
                i0 i0Var = i0.this;
                i0Var.f6290j = i0Var.f6291k;
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            int i2 = time.year;
            z.k.s(227, 167, 7, l0.c0.L1(i2 / 100), l0.c0.L1(i2 % 100), l0.c0.L1(time.month + 1), l0.c0.L1(time.monthDay), l0.c0.L1(time.hour), l0.c0.L1(time.minute), l0.c0.L1(time.second));
            switch (pt.f9195c) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 11:
                case 14:
                case 15:
                case 16:
                case 17:
                case 48:
                case 51:
                    z.k.s(227, 238, 2, 102, 0);
                    z.k.s(227, 128, 2, i.a.Theme_actionModePopupWindowStyle, 0);
                    break;
                case 12:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 28:
                case 30:
                case 32:
                case 34:
                case 36:
                case 38:
                case 40:
                case 42:
                case 44:
                case 46:
                case 49:
                case 52:
                    z.k.s(227, 238, 2, 102, 1);
                    z.k.s(227, 128, 2, i.a.Theme_actionModePopupWindowStyle, 1);
                    break;
                case 13:
                case 19:
                case 21:
                case 23:
                case 25:
                case 27:
                case 29:
                case 31:
                case 33:
                case 35:
                case 37:
                case 39:
                case 41:
                case 43:
                case 45:
                case 47:
                case 50:
                case 53:
                    z.k.s(227, 238, 2, 102, 2);
                    z.k.s(227, 128, 2, i.a.Theme_actionModePopupWindowStyle, 2);
                    break;
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(i0.this.f6296p);
            st.z0(147, 0);
            i0.this.f6294n = (byte) 5;
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i0 i0Var = i0.this;
            byte b2 = (byte) (i0Var.f6294n - 1);
            i0Var.f6294n = b2;
            if (b2 > 0) {
                z.k.s(227, 129, 1, u0.b.f17301a0);
                int i2 = u0.b.f17301a0;
            } else {
                l0.b0.p0(i0Var.f6296p);
                i0.this.f6294n = (byte) 5;
            }
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i0.a3();
        }
    }

    public static void a3() {
        int[] iArr = new int[8];
        int i2 = 0;
        iArr[0] = 192;
        iArr[1] = 6;
        int i3 = u0.b.D;
        if (i3 == 1) {
            int i4 = w0.d.f17793j;
            int i5 = w0.d.f17791h;
            if (i5 == 65536 || i5 == 65537 || i5 == 65538) {
                if (i4 >= 65536) {
                    i4 -= 65536;
                }
                iArr[2] = 1;
                int i6 = w0.d.f17792i;
                iArr[3] = (i6 >> 8) & 255;
                iArr[4] = i6 & 255;
                iArr[6] = (w0.d.f17791h - 65536) + 1;
            } else if (i5 == 0 || i5 == 1) {
                iArr[2] = 2;
                int i7 = w0.d.f17792i;
                iArr[3] = (i7 >> 8) & 255;
                iArr[4] = i7 & 255;
                iArr[6] = (w0.d.f17791h - 0) + 1;
            }
            int i8 = i4 % 6;
            if (i8 != 0 || i4 == 0) {
                iArr[5] = i8;
            } else {
                iArr[5] = 6;
            }
            iArr[7] = 0;
        } else if (i3 == 2 || i3 == 3) {
            iArr[2] = 5;
            int i9 = u0.b.v3;
            iArr[3] = (i9 >> 8) & 255;
            iArr[4] = i9 & 255;
            int i10 = u0.b.u3;
            iArr[5] = (i10 >> 8) & 255;
            iArr[6] = i10 & 255;
            int i11 = u0.b.p3;
            if (i11 == 0) {
                iArr[7] = 1;
            } else if (i11 == 2) {
                iArr[7] = 0;
            } else if (i11 == 7) {
                iArr[7] = 3;
            } else if (i11 == 6) {
                iArr[7] = 2;
            } else {
                iArr[7] = 0;
            }
        } else if (i3 == 4) {
            iArr[2] = 3;
            int i12 = o0.e.C;
            iArr[3] = (i12 >> 8) & 255;
            iArr[4] = i12 & 255;
            int i13 = o0.e.B;
            iArr[5] = (i13 >> 8) & 255;
            iArr[6] = i13 & 255;
            int i14 = o0.e.A;
            if (i14 == 1) {
                iArr[7] = 1;
            } else if (i14 == 2) {
                iArr[7] = 0;
            } else if (i14 == 4) {
                iArr[7] = 3;
            } else if (i14 == 5) {
                iArr[7] = 2;
            } else {
                iArr[7] = 0;
            }
        } else if (i3 == 8 || i3 == 10) {
            iArr[2] = 4;
            int i15 = u0.b.v3;
            iArr[3] = (i15 >> 8) & 255;
            iArr[4] = i15 & 255;
            int i16 = u0.b.u3;
            iArr[5] = (i16 >> 8) & 255;
            iArr[6] = i16 & 255;
            int i17 = u0.b.p3;
            if (i17 == 0) {
                iArr[7] = 1;
            } else if (i17 == 2) {
                iArr[7] = 0;
            } else if (i17 == 7) {
                iArr[7] = 3;
            } else if (i17 == 6) {
                iArr[7] = 2;
            } else {
                iArr[7] = 0;
            }
        } else {
            iArr[2] = 7;
        }
        if (u0.b.f17301a0 == 0) {
            iArr[2] = 0;
        }
        int[] iArr2 = new int[9];
        iArr2[0] = 227;
        while (i2 < 8) {
            int i18 = i2 + 1;
            iArr2[i18] = iArr[i2];
            i2 = i18;
        }
        z.k.s(iArr2);
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    @Override // k0.nt
    public void S2() {
        /*
            Method dump skipped, instruction units count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k0.i0.S2():void");
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 == 40) {
            int i4 = bArr[i2 + 2] & 255;
            int i5 = i4 & 127;
            u0.d.A3((i4 & 128) != 0 ? 1000 - (i5 * 10) : (i5 * 10) + 1000);
        }
        if (b2 == 41) {
            st.i(bArr[i2 + 3] & 255, bArr[i2 + 2] & 255, true, 540);
            return;
        }
        if (b2 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 64) {
            int i6 = bArr[i2 + 2] & 255;
            if (i6 == 0) {
                st.z0(99, bArr[i2 + 3] & 255);
                return;
            }
            if (i6 == 1) {
                st.z0(100, bArr[i2 + 3] & 255);
                return;
            }
            if (i6 == 2) {
                st.z0(101, bArr[i2 + 3] & 255);
                return;
            }
            if (i6 == 3) {
                st.z0(102, bArr[i2 + 3] & 255);
                return;
            }
            if (i6 == 4) {
                st.z0(103, bArr[i2 + 3] & 255);
                return;
            }
            if (i6 == 240) {
                st.z0(111, bArr[i2 + 3] & 255);
                return;
            }
            if (i6 == 243) {
                st.z0(112, bArr[i2 + 3] & 255);
                return;
            }
            if (i6 == 244) {
                st.z0(113, bArr[i2 + 3] & 255);
                return;
            }
            switch (i6) {
                case 16:
                    st.z0(104, bArr[i2 + 3] & 255);
                    break;
                case 17:
                    st.z0(105, bArr[i2 + 3] & 255);
                    break;
                case 18:
                    st.z0(106, bArr[i2 + 3] & 255);
                    break;
                case 19:
                    st.z0(107, bArr[i2 + 3] & 255);
                    break;
                case 20:
                    st.z0(126, bArr[i2 + 3] & 255);
                    break;
                case 21:
                    st.z0(132, bArr[i2 + 3] & 255);
                    break;
                default:
                    switch (i6) {
                        case 32:
                            st.z0(108, bArr[i2 + 3] & 255);
                            break;
                        case 33:
                            st.z0(133, bArr[i2 + 3] & 255);
                            break;
                        case 34:
                            st.z0(136, bArr[i2 + 3] & 255);
                            break;
                        case 35:
                            st.z0(137, bArr[i2 + 3] & 255);
                            break;
                        default:
                            switch (i6) {
                                case 48:
                                    st.z0(109, bArr[i2 + 3] & 255);
                                    break;
                                case 49:
                                    st.z0(110, bArr[i2 + 3] & 255);
                                    break;
                                case 50:
                                    st.z0(127, bArr[i2 + 3] & 255);
                                    break;
                                case 51:
                                    st.z0(128, bArr[i2 + 3] & 255);
                                    break;
                                case 52:
                                    st.z0(129, bArr[i2 + 3] & 255);
                                    break;
                                case 53:
                                    st.z0(130, bArr[i2 + 3] & 255);
                                    break;
                                case 54:
                                    st.z0(131, bArr[i2 + 3] & 255);
                                    break;
                                case 55:
                                    st.z0(134, bArr[i2 + 3] & 255);
                                    break;
                                case 56:
                                    st.z0(135, bArr[i2 + 3] & 255);
                                    break;
                                case 57:
                                    st.z0(138, bArr[i2 + 3] & 255);
                                    break;
                                case 58:
                                    st.z0(139, bArr[i2 + 3] & 255);
                                    break;
                                case 59:
                                    st.z0(140, bArr[i2 + 3] & 255);
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
        if (b2 == 96) {
            st.z0(147, 1);
            st.z0(141, bArr[i2 + 2] & 255);
            int i7 = i2 + 3;
            st.z0(142, (bArr[i7] >> 4) & 15);
            st.z0(143, (bArr[i7] >> 1) & 7);
            st.z0(144, (bArr[i7] >> 0) & 1);
            int i8 = i2 + 4;
            st.z0(145, (bArr[i8] >> 4) & 15);
            st.z0(146, (bArr[i8] >> 0) & 15);
            return;
        }
        if (b2 == 80) {
            int i9 = bArr[i2 + 2] & 255;
            if (i9 == 0) {
                st.z0(116, ((bArr[i2 + 3] << 8) & 65280) | (bArr[i2 + 4] & 255));
                st.z0(117, (bArr[i2 + 6] & 255) | (65280 & (bArr[i2 + 5] << 8)));
                return;
            }
            if (i9 == 1) {
                st.z0(118, ((bArr[i2 + 3] << 8) & 65280) | (bArr[i2 + 4] & 255));
                st.z0(119, bArr[i2 + 5] & 255);
                st.z0(120, ((bArr[i2 + 6] << 16) & Spanned.SPAN_PRIORITY) | ((bArr[i2 + 7] << 8) & 65280) | (bArr[i2 + 8] & 255));
                st.z0(121, (bArr[i2 + 10] & 255) | (65280 & (bArr[i2 + 9] << 8)) | (16711680 & (bArr[i2 + 11] << 16)));
                return;
            }
            if (i9 != 2) {
                return;
            }
            st.z0(122, ((bArr[i2 + 3] << 8) & 65280) | (bArr[i2 + 4] & 255));
            st.z0(123, bArr[i2 + 5] & 255);
            st.z0(124, ((bArr[i2 + 6] << 16) & Spanned.SPAN_PRIORITY) | ((bArr[i2 + 7] << 8) & 65280) | (bArr[i2 + 8] & 255));
            st.z0(125, (bArr[i2 + 10] & 255) | (65280 & (bArr[i2 + 9] << 8)) | (16711680 & (bArr[i2 + 11] << 16)));
            return;
        }
        if (b2 == 81) {
            st.z0(148, bArr[i2 + 2] & 255);
            return;
        }
        switch (b2) {
            case 32:
                if (pt.a()) {
                    byte b3 = bArr[i2 + 2];
                    byte b4 = bArr[i2 + 3];
                    this.f6283c = b3 & 255;
                    int i10 = 0;
                    while (true) {
                        iArr = this.f6284d;
                        if (i10 < iArr.length) {
                            int i11 = this.f6283c;
                            if (i11 != iArr[i10][0]) {
                                i10++;
                            } else if (i11 != 0) {
                                this.f6282b = i10;
                            }
                        }
                    }
                    int i12 = this.f6283c;
                    if (i12 == 129) {
                        for (int i13 = 0; i13 < (b4 & 255); i13++) {
                            l0.b0.l0(7, 0);
                        }
                        l0.b0.l0(7, 1);
                    } else if (i12 == 130) {
                        for (int i14 = 0; i14 < (b4 & 255); i14++) {
                            l0.b0.l0(8, 0);
                        }
                        l0.b0.l0(8, 1);
                    } else if (i12 == 241) {
                        for (int i15 = 0; i15 < (b4 & 255); i15++) {
                            l0.b0.l0(31, 0);
                        }
                        l0.b0.l0(31, 1);
                    } else if (i12 != 242) {
                        int i16 = b4 & 255;
                        if (i16 == 1) {
                            if (i10 < iArr.length) {
                                l0.b0.l0(iArr[i10][1], 0);
                            }
                        } else if (i16 == 0) {
                            int i17 = this.f6282b;
                            if (i17 < iArr.length && i17 != 255) {
                                l0.b0.l0(iArr[i17][1], 1);
                            }
                            this.f6282b = 255;
                        }
                    } else {
                        for (int i18 = 0; i18 < (b4 & 255); i18++) {
                            l0.b0.l0(30, 0);
                        }
                        l0.b0.l0(30, 1);
                    }
                }
                break;
            case 33:
                int i19 = bArr[i2 + 2] & 255;
                int i20 = bArr[i2 + 3] & 255;
                int i21 = bArr[i2 + 4] & 255;
                int i22 = bArr[i2 + 5] & 255;
                int i23 = bArr[i2 + 6] & 255;
                int i24 = bArr[i2 + 7] & 255;
                st.z0(10, (i19 >> 7) & 1);
                st.z0(11, (i19 >> 6) & 1);
                st.z0(12, (i19 >> 5) & 1);
                st.z0(65, (i19 >> 4) & 1);
                st.z0(13, (i19 >> 3) & 1);
                st.z0(62, (i19 >> 2) & 1);
                st.z0(15, (i19 >> 1) & 1);
                st.z0(16, i19 & 1);
                st.z0(18, (i20 >> 7) & 1);
                st.z0(19, (i20 >> 6) & 1);
                st.z0(20, (i20 >> 5) & 1);
                st.z0(21, i20 & 15);
                if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                    st.z0(27, i22 & 255);
                    st.z0(28, i21 & 255);
                } else {
                    st.z0(27, i21 & 255);
                    st.z0(28, i22 & 255);
                }
                st.z0(53, (i23 >> 6) & 1);
                st.z0(29, (i24 >> 4) & 15);
                st.z0(30, i24 & 15);
                break;
            case 34:
                if (pt.a()) {
                    u0.d.R2(l0.c0.u1(bArr[i2 + 2] & 255));
                    u0.d.S2(l0.c0.u1(bArr[i2 + 3] & 255));
                    u0.d.T2(l0.c0.u1(bArr[i2 + 4] & 255));
                    u0.d.U2(l0.c0.u1(bArr[i2 + 5] & 255));
                }
                break;
            case 35:
                if (pt.a()) {
                    u0.d.D2(l0.c0.u1(bArr[i2 + 2] & 255));
                    u0.d.E2(l0.c0.u1(bArr[i2 + 3] & 255));
                    u0.d.F2(l0.c0.u1(bArr[i2 + 4] & 255));
                    u0.d.G2(l0.c0.u1(bArr[i2 + 5] & 255));
                }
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
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f6295o);
        l0.b0.p0(this.f6296p);
        st.r0(this.f6293m);
        o1.h.f16860a.d(this.f6292l);
        w0.e.f17810a.d(this.f6297q);
        w0.e.f17814e.d(this.f6297q);
        u0.c.f17388t.d(this.f6297q);
        u0.c.f17387s.d(this.f6297q);
        u0.c.f17369a.d(this.f6297q);
        l0.b0.p0(this.f6297q);
        h0.d.f2525c.d(this.f6285e);
        h0.d.f2523a.d(this.f6285e);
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
            z.k.s(227, 128, 2, iArr[0], iArr[1]);
        } else if (i2 == 1) {
            z.k.s(227, 144, 2, iArr[0], iArr[1]);
        } else {
            if (i2 != 2) {
                return;
            }
            z.k.s(227, 138, 2, iArr[0], iArr[1]);
        }
    }
}
