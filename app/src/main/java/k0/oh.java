package k0;

import android.media.videoeditor.MediaArtistNativeHelper;
import android.os.SystemProperties;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class oh extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8647b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8648c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f8649d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{11, 3}, new int[]{12, 4}, new int[]{6, 12}, new int[]{7, 2}, new int[]{9, 18}, new int[]{10, 26}, new int[]{18, 13}, new int[]{128, 0}, new int[]{129, 21}, new int[]{132, 6}, new int[]{133, 18}, new int[]{134, 1}, new int[]{135, 54}, new int[]{136, 55}, new int[]{139, 58}, new int[]{140, 16}, new int[]{142, 5}, new int[]{48, 7}, new int[]{49, 8}, new int[]{50, 28}, new int[]{51, 27}, new int[]{52, 34}, new int[]{53, 35}, new int[]{54, 32}, new int[]{55, 33}, new int[]{56, 29}, new int[]{64, 40}, new int[]{65, 41}, new int[]{66, 42}, new int[]{67, 43}, new int[]{68, 44}, new int[]{69, 45}, new int[]{70, 7}, new int[]{71, 3}, new int[]{72, 8}, new int[]{73, 4}, new int[]{80, 62}, new int[]{153, -1}};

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
        otVar.f8830g = 0;
        otVar.f8833j = 0;
        otVar.f8838o = 0;
        int i2 = pt.f9191a;
        if (i2 == 3932599 || i2 == 11534788) {
            otVar.f8837n = 1;
        } else {
            otVar.f8837n = 0;
        }
        u0.c.f17381m.a(l0.c0.f13064n, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int[][] iArr;
        int i7;
        byte b2 = bArr[i2];
        if (b2 == 17) {
            int i8 = bArr[i2 + 2] & 255;
            int i9 = bArr[i2 + 3] & 255;
            int i10 = bArr[i2 + 4] & 255;
            int i11 = i2 + 5;
            int i12 = bArr[i11] & 255;
            int i13 = i2 + 6;
            int i14 = bArr[i13] & 255;
            byte b3 = bArr[i2 + 7];
            st.z0(11, (i8 >> 6) & 1);
            st.z0(12, (i8 >> 4) & 3);
            st.z0(13, (i8 >> 3) & 1);
            st.z0(16, (i8 >> 1) & 1);
            if (i9 != 1) {
                if (i9 == 2) {
                    i4 = 0;
                    i6 = 1;
                } else if (i9 == 3) {
                    i4 = 0;
                    i6 = 0;
                    i5 = 1;
                } else if (i9 == 4) {
                    i6 = 0;
                    i4 = 1;
                    i5 = 1;
                } else if (i9 != 5) {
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
                i5 = 0;
                i6 = 1;
            }
            st.z0(18, i4);
            st.z0(19, i6);
            st.z0(20, i5);
            if (i10 == 0) {
                st.z0(10, 0);
            } else {
                st.z0(10, 1);
            }
            st.z0(21, i10);
            if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                i12 = bArr[i13] & 255;
                i14 = bArr[i11] & 255;
            }
            if (i12 == 0) {
                st.z0(27, -2);
            } else if (i12 == 30) {
                st.z0(27, -3);
            } else {
                st.z0(27, i12);
            }
            if (i14 == 0) {
                st.z0(28, -2);
                return;
            } else if (i14 == 30) {
                st.z0(28, -3);
                return;
            } else {
                st.z0(28, i14);
            }
        }
        if (b2 == 40) {
            int i15 = bArr[i2 + 2] & 255;
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(2, (i15 >> 6) & 1);
                st.z0(1, (i15 >> 7) & 1);
            } else {
                st.z0(2, (i15 >> 7) & 1);
                st.z0(1, (i15 >> 6) & 1);
            }
            st.z0(4, (i15 >> 5) & 1);
            st.z0(3, (i15 >> 4) & 1);
            st.z0(0, (i15 >> 2) & 1);
            st.z0(5, (i15 >> 3) & 1);
            return;
        }
        if (b2 == 48) {
            if (App.c().getResources().getConfiguration().orientation == 1) {
                st.l(bArr[i2 + 2], bArr[i2 + 3], false, 5780);
                return;
            } else {
                st.l(bArr[i2 + 2], bArr[i2 + 3], false, MediaArtistNativeHelper.AudioSamplingFrequency.FREQ_12000);
                return;
            }
        }
        if (b2 == 56) {
            st.z0(100, ((bArr[i2 + 2] << 8) & 65280) | (bArr[i2 + 3] & 255));
            st.z0(101, ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 5] & 255));
            st.z0(102, ((bArr[i2 + 6] << 8) & 65280) | (bArr[i2 + 7] & 255));
            st.z0(103, (bArr[i2 + 9] & 255) | ((bArr[i2 + 8] << 8) & 65280));
            return;
        }
        if (b2 == 65) {
            int i16 = bArr[i2 + 2] & 255;
            st.z0(98, (i16 >> 1) & 1);
            st.z0(99, (i16 >> 0) & 1);
            return;
        }
        if (b2 == 125) {
            if ((bArr[i2 + 2] & 255) != 1) {
                return;
            }
            int i17 = i2 + 3;
            l0.c0.a((bArr[i17] >> 3) & 1, (bArr[i17] >> 4) & 1, 0);
            o1.x.C(pt.f9201f, 1049, new int[]{11, bArr[i17] & 255}, null, null);
            return;
        }
        if (b2 == 127) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        switch (b2) {
            case 33:
                byte b4 = bArr[i2 + 2];
                byte b5 = bArr[i2 + 3];
                this.f8648c = b4 & 255;
                int i18 = 0;
                while (true) {
                    iArr = this.f8649d;
                    if (i18 < iArr.length) {
                        int i19 = this.f8648c;
                        if (i19 != iArr[i18][0]) {
                            i18++;
                        } else if (i19 != 0) {
                            this.f8647b = i18;
                        }
                    }
                }
                if ((b5 & 255) == 1 && (i7 = this.f8647b) < iArr.length && i7 != 255) {
                    l0.b0.l0(iArr[i7][1], 0);
                    l0.b0.l0(this.f8649d[this.f8647b][1], 1);
                    this.f8647b = 255;
                    break;
                }
                break;
            case 34:
                u0.d.R2(l0.c0.c1(bArr[i2 + 2] & 255));
                u0.d.S2(l0.c0.c1(bArr[i2 + 3] & 255));
                u0.d.T2(l0.c0.c1(bArr[i2 + 4] & 255));
                u0.d.U2(l0.c0.c1(bArr[i2 + 5] & 255));
                break;
            case 35:
                u0.d.D2(l0.c0.c1(bArr[i2 + 2] & 255));
                u0.d.E2(l0.c0.c1(bArr[i2 + 3] & 255));
                u0.d.F2(l0.c0.c1(bArr[i2 + 4] & 255));
                u0.d.G2(l0.c0.c1(bArr[i2 + 5] & 255));
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(l0.c0.f13064n);
        l0.b0.p0(l0.c0.f13065o);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 104) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            z.k.s(227, 134, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 1) {
            z.k.s(227, 224, 2, iArr[0], iArr[1]);
        } else if (i2 == 1029 && iArr[0] == 0) {
            z.k.s(227, -125, 4, (iArr[1] >> 8) & 255, iArr[1] & 255, (iArr[2] >> 8) & 255, iArr[2] & 255);
        }
    }
}
