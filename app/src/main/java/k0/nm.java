package k0;

import android.os.SystemProperties;
import android.text.format.Time;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class nm extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8415c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f8416d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 3}, new int[]{4, 4}, new int[]{5, 12}, new int[]{6, 2}, new int[]{7, 18}, new int[]{8, 26}, new int[]{9, 5}, new int[]{10, 6}, new int[]{11, 0}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f8417e = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            z.k.s(227, 130, 2, (byte) time.hour, (byte) time.minute);
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        if (App.c().getResources().getConfiguration().orientation == 1) {
            ot otVar = this.f8513a;
            otVar.f8824a = new String[]{"com.syu.canbus"};
            otVar.f8832i = 0;
        } else {
            if (pt.f9195c == 158) {
                this.f8513a.f8824a = new String[]{"com.syu.canbus"};
            } else {
                this.f8513a.f8824a = null;
            }
            this.f8513a.f8832i = 1;
        }
        ot otVar2 = this.f8513a;
        otVar2.f8828e = 1;
        otVar2.f8829f = 1;
        otVar2.f8830g = 0;
        otVar2.f8838o = 0;
        u0.c.f17381m.a(l0.c0.f13064n, 1);
        st.A(this.f8417e);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4;
        int i5;
        int i6;
        byte b2 = bArr[i2];
        if (b2 == -1) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
        }
        if (b2 == 41) {
            st.i(bArr[i2 + 2], bArr[i2 + 3], false, 6592);
            return;
        }
        if (b2 == 58) {
            byte b3 = bArr[i2 + 2];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(1, (b3 >> 4) & 1);
                st.z0(2, (b3 >> 5) & 1);
            } else {
                st.z0(1, (b3 >> 5) & 1);
                st.z0(2, (b3 >> 4) & 1);
            }
            st.z0(3, (b3 >> 3) & 1);
            st.z0(4, (b3 >> 2) & 1);
            st.z0(5, (b3 >> 1) & 1);
            st.z0(0, (b3 >> 0) & 1);
            return;
        }
        if (b2 == 66) {
            st.z0(98, bArr[i2 + 2] & 255);
            st.z0(99, bArr[i2 + 3] & 255);
            st.z0(100, ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 5] & 255));
            st.z0(101, ((bArr[i2 + 6] << 8) & 65280) | (bArr[i2 + 7] & 255));
            st.z0(102, ((bArr[i2 + 8] << 8) & 65280) | (bArr[i2 + 9] & 255));
            st.z0(103, bArr[i2 + 10] & 255);
            st.z0(104, bArr[i2 + 11] & 255);
            st.z0(105, ((bArr[i2 + 12] << 8) & 65280) | (bArr[i2 + 13] & 255));
            st.z0(106, ((bArr[i2 + 14] << 8) & 65280) | (bArr[i2 + 15] & 255));
            st.z0(107, bArr[i2 + 16] & 255);
            st.z0(108, bArr[i2 + 17] & 255);
            st.z0(109, bArr[i2 + 18] & 255);
            return;
        }
        if (b2 == 125) {
            if ((bArr[i2 + 2] & 255) != 1) {
                return;
            }
            int i7 = i2 + 3;
            l0.c0.a((bArr[i7] >> 3) & 1, (bArr[i7] >> 4) & 1, 0);
            o1.x.C(pt.f9201f, 1049, new int[]{11, bArr[i7] & 255}, null, null);
            return;
        }
        switch (b2) {
            case 32:
                byte b4 = bArr[i2 + 2];
                byte b5 = bArr[i2 + 3];
                this.f8415c = b4 & 255;
                int i8 = 0;
                while (true) {
                    iArr = this.f8416d;
                    if (i8 < iArr.length) {
                        int i9 = this.f8415c;
                        if (i9 != iArr[i8][0]) {
                            i8++;
                        } else if (i9 != 0) {
                            this.f8414b = i8;
                        }
                    }
                }
                int i10 = b5 & 255;
                if (i10 != 1) {
                    if (i10 == 0) {
                        int i11 = this.f8414b;
                        if (i11 < iArr.length && i11 != 255) {
                            l0.b0.l0(iArr[i11][1], 1);
                        }
                        this.f8414b = 255;
                    }
                } else if (i8 < iArr.length) {
                    l0.b0.l0(iArr[i8][1], 0);
                }
                break;
            case 33:
                byte b6 = bArr[i2 + 2];
                byte b7 = bArr[i2 + 3];
                byte b8 = bArr[i2 + 4];
                byte b9 = bArr[i2 + 5];
                st.z0(54, (b6 >> 6) & 1);
                st.z0(63, (b6 >> 5) & 1);
                st.z0(13, (b6 >> 4) & 1);
                st.z0(11, (b6 >> 3) & 1);
                st.z0(12, (b6 >> 2) & 1);
                st.z0(16, (b6 >> 0) & 1);
                st.z0(21, b7 & 255);
                int i12 = b8 & 255;
                if (i12 != 0) {
                    if (i12 == 1) {
                        i4 = 0;
                        i6 = 1;
                    } else if (i12 == 2) {
                        i4 = 0;
                        i6 = 0;
                        i5 = 1;
                    } else if (i12 == 3) {
                        i6 = 0;
                        i5 = 0;
                        i4 = 1;
                    } else if (i12 != 4) {
                        i4 = 0;
                        i6 = 0;
                    } else {
                        i6 = 0;
                        i4 = 1;
                        i5 = 1;
                    }
                    i5 = i6;
                } else {
                    i4 = 0;
                    i5 = 0;
                    i6 = 1;
                }
                st.z0(65, i4);
                st.z0(18, i4);
                st.z0(19, i6);
                st.z0(20, i5);
                st.z0(77, i12);
                int i13 = b9 & 255;
                st.z0(27, i13);
                st.z0(28, i13);
                break;
            case 34:
                u0.d.R2(l0.c0.s1(bArr[i2 + 2] & 255));
                u0.d.S2(l0.c0.s1(bArr[i2 + 3] & 255));
                u0.d.T2(l0.c0.s1(bArr[i2 + 4] & 255));
                u0.d.U2(l0.c0.s1(bArr[i2 + 5] & 255));
                break;
            case 35:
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
                u0.d.D2(l0.c0.s1(bArr[i14] & 255));
                u0.d.E2(l0.c0.s1(bArr[i16] & 255));
                u0.d.F2(l0.c0.s1(bArr[i18] & 255));
                u0.d.G2(l0.c0.s1(bArr[i20] & 255));
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(l0.c0.f13064n);
        l0.b0.p0(l0.c0.f13065o);
        st.r0(this.f8417e);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 110) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0 && iArr != null && iArr.length > 0) {
            z.k.s(227, 224, 2, (byte) iArr[0], (byte) iArr[1]);
        }
    }
}
