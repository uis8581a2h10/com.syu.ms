package k0;

import android.content.Intent;
import android.text.Spanned;
import android.text.format.Time;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class rr extends nt {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static int f9985o;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9987c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f9988d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 3}, new int[]{4, 4}, new int[]{6, 12}, new int[]{7, 2}, new int[]{8, 18}, new int[]{9, 26}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9989e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9990f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f9991g = new a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f9992h = new b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f9993i = new c();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public o1.g0 f9994j = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f9995k = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f9996l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f9997m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f9998n = 0;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(rr.this.f9992h);
            rr.this.f9990f = 5;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            rr rrVar = rr.this;
            int i2 = rrVar.f9990f - 1;
            rrVar.f9990f = i2;
            if (i2 <= 0) {
                l0.b0.p0(rrVar.f9992h);
                rr.this.f9990f = 6;
                return;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            if (u0.b.f17301a0 == 1) {
                int unused = rr.f9985o = rr.this.f9994j.b(1, 0);
                st.z0(126, rr.f9985o);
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
            st.z0(127, time.hour);
            st.z0(128, time.minute);
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        this.f9994j.a();
        u0.c.f17381m.a(this.f9991g, 1);
        st.A(this.f9993i);
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 0;
        otVar.f8829f = 0;
        otVar.f8830g = 0;
        otVar.f8833j = 0;
        otVar.f8835l = 0;
        otVar.f8838o = 0;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4;
        int i5;
        byte b2 = bArr[i2];
        if (b2 == 32) {
            int i6 = bArr[i2 + 3] & 255;
            this.f9987c = bArr[i2 + 2] & 255;
            int i7 = 0;
            while (true) {
                iArr = this.f9988d;
                if (i7 >= iArr.length) {
                    break;
                }
                int i8 = this.f9987c;
                if (i8 == iArr[i7][0]) {
                    if (i8 == 0) {
                        break;
                    }
                    this.f9986b = i7;
                    break;
                }
                i7++;
            }
            int i9 = i6 & 255;
            if (i9 == 1) {
                if (i7 < iArr.length) {
                    l0.b0.l0(iArr[i7][1], 0);
                    return;
                }
                return;
            } else {
                if (i9 == 0) {
                    int i10 = this.f9986b;
                    if (i10 < iArr.length) {
                        i4 = 255;
                        if (i10 != 255) {
                            l0.b0.l0(iArr[i10][1], 1);
                        }
                    } else {
                        i4 = 255;
                    }
                    this.f9986b = i4;
                    return;
                }
                return;
            }
        }
        if (b2 == 41) {
            int i11 = i2 + 2;
            st.z0(11, (bArr[i11] >> 6) & 1);
            st.z0(13, (bArr[i11] >> 5) & 1);
            st.z0(16, (bArr[i11] >> 4) & 1);
            st.z0(65, (bArr[i11] >> 3) & 1);
            st.z0(20, (bArr[i11] >> 2) & 1);
            st.z0(19, (bArr[i11] >> 1) & 1);
            st.z0(12, (bArr[i11] >> 0) & 1);
            st.z0(27, bArr[i2 + 3] & 255);
            st.z0(21, bArr[i2 + 4] & 3);
            st.z0(80, bArr[i2 + 5] & 255);
            u0.d.B3((bArr[i2 + 7] * 10) + 1000);
            return;
        }
        if (b2 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 65 && pt.f9191a != 2884039) {
            int i12 = i2 + 2;
            byte b3 = bArr[i12];
            if (b3 == 1) {
                int i13 = i2 + 3;
                int i14 = i2 + 4;
                int i15 = i2 + 5;
                o1.x.C(pt.f9201f, 1049, new int[]{23, bArr[i12], bArr[i13], bArr[i14], bArr[i15]}, null, null);
                st.z0(98, (bArr[i13] >> 7) & 1);
                st.z0(120, (bArr[i13] >> 6) & 1);
                st.z0(99, (bArr[i13] >> 0) & 15);
                st.z0(100, (bArr[i14] >> 7) & 1);
                st.z0(101, (bArr[i14] >> 6) & 1);
                st.z0(102, (bArr[i14] >> 5) & 1);
                st.z0(103, (bArr[i14] >> 4) & 1);
                st.z0(104, (bArr[i15] >> 7) & 1);
                st.z0(106, (bArr[i15] >> 5) & 1);
                st.z0(107, (bArr[i15] >> 4) & 1);
                st.z0(105, (bArr[i15] >> 6) & 1);
                st.z0(108, (bArr[i15] >> 3) & 1);
                st.z0(109, (bArr[i15] >> 2) & 1);
                st.z0(110, (bArr[i15] >> 1) & 1);
                int i16 = (bArr[i13] >> 5) & 1;
                if (this.f9990f == 6) {
                    this.f9997m = i16;
                    if (i16 == 1) {
                        d3();
                        return;
                    } else {
                        if (st.j0().equals("com.syu.carinfo.zhtd.bmw.ZH2PilotcarChargeCarinfoAct")) {
                            l0.b0.l0(6, 0);
                            l0.b0.l0(6, 1);
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            if (b3 == 2) {
                int i17 = i2 + 3;
                int i18 = i2 + 4;
                int i19 = i2 + 5;
                int i20 = i2 + 6;
                int i21 = i2 + 7;
                int i22 = i2 + 8;
                int i23 = i2 + 9;
                int i24 = i2 + 10;
                o1.x.C(pt.f9201f, 1049, new int[]{23, bArr[i12], bArr[i17], bArr[i18], bArr[i19], bArr[i20], bArr[i21], bArr[i22], bArr[i23], bArr[i24]}, null, null);
                st.z0(111, ((bArr[i17] << 16) & Spanned.SPAN_PRIORITY) | ((bArr[i18] << 8) & 65280) | (bArr[i19] & 255));
                st.z0(112, ((bArr[i20] << 8) & 65280) | (bArr[i21] & 255));
                st.z0(113, ((bArr[i22] << 8) & 65280) | (bArr[i23] & 255));
                st.z0(114, bArr[i24] & 255);
                return;
            }
            if (b3 != 3) {
                if (b3 != 4) {
                    return;
                }
                int i25 = i2 + 3;
                int i26 = i2 + 4;
                int i27 = i2 + 5;
                int i28 = i2 + 6;
                int i29 = i2 + 7;
                int i30 = i2 + 8;
                int i31 = i2 + 9;
                int i32 = i2 + 10;
                o1.x.C(pt.f9201f, 1049, new int[]{23, bArr[i12], bArr[i25], bArr[i26], bArr[i27], bArr[i28], bArr[i29], bArr[i30], bArr[i31], bArr[i32]}, null, null);
                st.z0(121, ((bArr[i25] << 8) & 65280) | (bArr[i26] & 255));
                st.z0(122, ((bArr[i27] << 8) & 65280) | (bArr[i28] & 255));
                st.z0(123, ((bArr[i29] << 8) & 65280) | (bArr[i30] & 255));
                st.z0(124, bArr[i31] & 255);
                st.z0(125, bArr[i32] & 255);
                return;
            }
            int i33 = i2 + 3;
            int i34 = i2 + 4;
            int i35 = i2 + 5;
            int i36 = i2 + 6;
            int i37 = i2 + 7;
            int i38 = i2 + 8;
            int i39 = i2 + 9;
            o1.x.C(pt.f9201f, 1049, new int[]{23, bArr[i12], bArr[i33], bArr[i34], bArr[i35], bArr[i36], bArr[i37], bArr[i38], bArr[i39]}, null, null);
            if (this.f9998n != (bArr[i33] & 255)) {
                int i40 = bArr[i33] & 255;
                this.f9998n = i40;
                if (i40 != 0 && i40 != 23 && i40 != 24) {
                    e3();
                } else if (st.j0().equals("com.syu.carinfo.zhtd.bmw.ZH2PilotcarWARNCodeinfoAct")) {
                    l0.b0.l0(6, 0);
                    i5 = 1;
                    l0.b0.l0(6, 1);
                }
                i5 = 1;
            } else {
                i5 = 1;
            }
            int[] iArr2 = new int[i5];
            iArr2[0] = bArr[i33] & 255;
            st.z0(115, iArr2);
            int[] iArr3 = new int[i5];
            iArr3[0] = bArr[i34] & 255;
            st.z0(116, iArr3);
            int[] iArr4 = new int[i5];
            iArr4[0] = ((bArr[i35] << 8) & 65280) | (bArr[i36] & 255);
            st.z0(117, iArr4);
            int[] iArr5 = new int[i5];
            iArr5[0] = bArr[i37] & 255;
            st.z0(118, iArr5);
            int[] iArr6 = new int[i5];
            iArr6[0] = (bArr[i39] & 255) | ((bArr[i38] << 8) & 65280);
            st.z0(119, iArr6);
        }
    }

    @Override // k0.nt
    public void W2() {
        this.f9994j.j();
        u0.c.f17381m.d(this.f9991g);
        l0.b0.p0(this.f9992h);
        st.r0(this.f9993i);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 129) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            l0.b0.l0(5, 0);
            l0.b0.l0(5, 1);
        } else if (i2 == 1) {
            f3();
        } else {
            if (i2 != 2) {
                return;
            }
            z.k.s(227, 198, 2, iArr[0], iArr[1]);
        }
    }

    public final void d3() {
        try {
            if (st.j0().equals("com.syu.carinfo.zhtd.bmw.ZH2PilotcarChargeCarinfoAct")) {
                return;
            }
            Intent intent = new Intent();
            intent.setClassName("com.syu.canbus", "com.syu.carinfo.zhtd.bmw.ZH2PilotcarChargeCarinfoAct");
            intent.addCategory(Intent.CATEGORY_DEFAULT);
            intent.setFlags(268435456);
            App.c().startActivity(intent);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void e3() {
        try {
            if (st.j0().equals("com.syu.carinfo.zhtd.bmw.ZH2PilotcarWARNCodeinfoAct")) {
                return;
            }
            Intent intent = new Intent();
            intent.setClassName("com.syu.canbus", "com.syu.carinfo.zhtd.bmw.ZH2PilotcarWARNCodeinfoAct");
            intent.addCategory(Intent.CATEGORY_DEFAULT);
            intent.setFlags(268435456);
            App.c().startActivity(intent);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void f3() {
        int i2 = pt.f9203g[111];
        f9985o = i2;
        st.z0(126, i2);
        int iB = this.f9994j.b(1, 0);
        int i3 = f9985o;
        if (iB != i3) {
            this.f9994j.g(1, i3);
        }
    }
}
