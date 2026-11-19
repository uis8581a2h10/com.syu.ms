package k0;

import android.net.wifi.BatchedScanSettings;
import android.os.SystemProperties;
import android.provider.CalendarContract;
import android.text.Spanned;

/* JADX INFO: loaded from: classes2.dex */
public class bp extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3771c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f3772d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{6, 13}, new int[]{7, 2}, new int[]{8, 18}, new int[]{9, 26}, new int[]{10, 1}, new int[]{11, 12}, new int[]{12, 0}, new int[]{13, 38}, new int[]{14, 5}, new int[]{15, 34}, new int[]{16, 35}, new int[]{17, 32}, new int[]{18, 33}, new int[]{19, 29}, new int[]{20, 7}, new int[]{21, 8}, new int[]{22, 31}, new int[]{23, 30}, new int[]{24, 24}, new int[]{25, 54}, new int[]{26, 18}, new int[]{27, 6}, new int[]{28, 9}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3773e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f3774f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f3775g = new b();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(bp.this.f3775g);
            bp.this.f3773e = 5;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            bp bpVar = bp.this;
            int i2 = bpVar.f3773e - 1;
            bpVar.f3773e = i2;
            if (i2 <= 0) {
                l0.b0.p0(bpVar.f3775g);
                bp.this.f3773e = 5;
            } else {
                z.k.s(227, 129, 1, u0.b.f17301a0);
                if (u0.b.f17301a0 == 1) {
                    z.k.s(227, 144, 2, 53, 0);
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
        u0.c.f17381m.a(this.f3774f, 1);
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 0;
        otVar.f8830g = 1;
        otVar.f8832i = 0;
        otVar.f8835l = 1;
        otVar.f8838o = 0;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 == 32) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            this.f3771c = b3 & 255;
            int i4 = 0;
            while (true) {
                iArr = this.f3772d;
                if (i4 >= iArr.length) {
                    break;
                }
                int i5 = this.f3771c;
                if (i5 == iArr[i4][0]) {
                    if (i5 == 0) {
                        break;
                    }
                    this.f3770b = i4;
                    break;
                }
                i4++;
            }
            switch (this.f3771c) {
                case 20:
                    for (int i6 = 0; i6 < (b4 & 255); i6++) {
                        l0.b0.l0(7, 0);
                    }
                    l0.b0.l0(7, 1);
                    break;
                case 21:
                    for (int i7 = 0; i7 < (b4 & 255); i7++) {
                        l0.b0.l0(8, 0);
                    }
                    l0.b0.l0(8, 1);
                    break;
                case 22:
                    for (int i8 = 0; i8 < (b4 & 255); i8++) {
                        l0.b0.l0(31, 0);
                    }
                    l0.b0.l0(31, 1);
                    break;
                case 23:
                    for (int i9 = 0; i9 < (b4 & 255); i9++) {
                        l0.b0.l0(30, 0);
                    }
                    l0.b0.l0(30, 1);
                    break;
                default:
                    int i10 = b4 & 255;
                    if (i10 == 1) {
                        if (i4 < iArr.length) {
                            l0.b0.l0(iArr[i4][1], 0);
                        }
                    } else if (i10 == 0) {
                        int i11 = this.f3770b;
                        if (i11 < iArr.length && i11 != 255) {
                            l0.b0.l0(iArr[i11][1], 1);
                        }
                        this.f3770b = 255;
                    }
                    break;
            }
        }
        if (b2 == 41) {
            st.i(bArr[i2 + 2], bArr[i2 + 3], false, BatchedScanSettings.MAX_INTERVAL_SEC);
            return;
        }
        if (b2 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 53) {
            st.z0(7, ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 5] & 255));
            st.z0(8, ((bArr[i2 + 9] << 16) & Spanned.SPAN_PRIORITY) | (65280 & (bArr[i2 + 10] << 8)) | (bArr[i2 + 11] & 255));
            int i12 = i2 + 12;
            st.z0(10, (bArr[i12] >> 6) & 1);
            int i13 = bArr[i2 + 8] & 255;
            u0.d.B3(((bArr[i12] >> 7) & 1) == 1 ? (268435456 | ((i13 * 9) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR)) & (-1) : (i13 * 5) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR);
            return;
        }
        switch (b2) {
            case 34:
                if (pt.a()) {
                    u0.d.R2(l0.c0.J1(bArr[i2 + 2] & 255));
                    u0.d.S2(l0.c0.J1(bArr[i2 + 3] & 255));
                    u0.d.T2(l0.c0.J1(bArr[i2 + 4] & 255));
                    u0.d.U2(l0.c0.J1(bArr[i2 + 5] & 255));
                }
                break;
            case 35:
                if (pt.a()) {
                    int i14 = i2 + 2;
                    int i15 = bArr[i14] & 255;
                    int i16 = i2 + 3;
                    int i17 = bArr[i16] & 255;
                    int i18 = i2 + 4;
                    int i19 = bArr[i18] & 255;
                    int i20 = i2 + 5;
                    int i21 = bArr[i20] & 255;
                    if (i15 == 0 && i17 == 0 && i19 == 0 && i21 == 0) {
                        u0.d.C2(0);
                    } else if ((l0.c0.f13057g != i15 || l0.c0.f13058h != i17 || l0.c0.f13059i != i19 || l0.c0.f13060j != i21) && u0.b.f17342o == 0) {
                        u0.d.C2(1);
                        l0.c0.f13061k = 4;
                        l0.b0.b(l0.c0.f13062l);
                    }
                    l0.c0.f13057g = i15;
                    l0.c0.f13058h = i17;
                    l0.c0.f13059i = i19;
                    l0.c0.f13060j = i21;
                    u0.d.D2(l0.c0.J1(bArr[i14] & 255));
                    u0.d.E2(l0.c0.J1(bArr[i16] & 255));
                    u0.d.F2(l0.c0.J1(bArr[i18] & 255));
                    u0.d.G2(l0.c0.J1(bArr[i20] & 255));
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
                st.z0(4, (b5 >> 5) & 1);
                st.z0(3, (b5 >> 4) & 1);
                st.z0(5, (b5 >> 3) & 1);
                st.z0(0, (b5 >> 2) & 1);
                st.a((bArr[i2 + 3] >> 6) & 1);
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f3774f);
        l0.b0.p0(this.f3775g);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 11) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            z.k.s(227, 144, 2, iArr[0], iArr[1]);
        } else {
            if (i2 != 1) {
                return;
            }
            z.k.s(227, 227, 1, iArr[0]);
        }
    }
}
