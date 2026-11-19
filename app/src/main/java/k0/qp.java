package k0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.drm.DrmManagerClient;
import android.net.ProxyProperties;
import android.os.Bundle;
import android.os.SystemProperties;
import android.text.format.Time;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class qp extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9658b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d f9661e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9659c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f9660d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{6, 12}, new int[]{7, 2}, new int[]{8, 18}, new int[]{9, 18}, new int[]{10, 26}, new int[]{11, 34}, new int[]{12, 35}, new int[]{13, 5}, new int[]{14, 29}, new int[]{15, 13}, new int[]{16, 13}, new int[]{17, 6}, new int[]{144, 54}, new int[]{145, 5}, new int[]{146, 34}, new int[]{147, 35}, new int[]{148, 32}, new int[]{149, 33}, new int[]{150, 29}, new int[]{i.a.Theme_actionModeWebSearchDrawable, 30}, new int[]{i.a.Theme_actionModePopupWindowStyle, 31}};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f9662f = ProxyProperties.LOCAL_EXCL_LIST;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f9663g = ProxyProperties.LOCAL_EXCL_LIST;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9664h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f9665i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f9666j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f9667k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f9668l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f9669m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f9670n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f9671o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Runnable f9672p = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Runnable f9673q = new b();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Runnable f9674r = new c();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (y0.f.f18050i == 1 || y0.f.C0 == 0) {
                z.k.s(227, 153, 1, 1);
            } else {
                z.k.s(227, 153, 1, 0);
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            z.k.s(227, 178, 6, (time.second << 2) & 252, (time.minute << 2) & 252, (time.hour << 2) & 252, (time.monthDay << 2) & 252, ((time.month + 1) << 2) & 252, ((time.year + DrmManagerClient.ERROR_UNKNOWN) << 2) & 252);
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            qp.this.a3();
        }
    }

    public class d extends BroadcastReceiver {
        public d() {
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0044 A[Catch: Exception -> 0x00f6, TryCatch #0 {Exception -> 0x00f6, blocks: (B:5:0x0022, B:7:0x002c, B:11:0x0039, B:13:0x003d, B:14:0x0044, B:16:0x004b, B:18:0x0053, B:20:0x0061, B:22:0x0067, B:23:0x0076, B:25:0x0080, B:26:0x0088, B:28:0x0092, B:29:0x00af, B:31:0x00b9, B:32:0x00c2, B:34:0x00cc, B:35:0x00d5, B:37:0x00df, B:39:0x00e5, B:41:0x00f0), top: B:46:0x0022 }] */
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            Bundle extras = intent.getExtras();
            if (!"AUTONAVI_STANDARD_BROADCAST_SEND".equals(action) || extras == null) {
                return;
            }
            try {
                boolean z2 = false;
                if (extras.getInt("KEY_TYPE") == 10019) {
                    int i2 = extras.getInt("EXTRA_STATE");
                    if (i2 != 2 && i2 != 39) {
                        switch (i2) {
                            case 8:
                            case 10:
                                qp qpVar = qp.this;
                                qpVar.f9671o = 1;
                                qpVar.f9670n = 1;
                                z2 = true;
                                break;
                            case 9:
                            case 11:
                            case 12:
                                qp qpVar2 = qp.this;
                                qpVar2.f9671o = 0;
                                qpVar2.f9670n = 0;
                                z2 = true;
                                break;
                        }
                    } else {
                        qp qpVar3 = qp.this;
                        qpVar3.f9671o = 0;
                        qpVar3.f9670n = 0;
                        z2 = true;
                    }
                }
                if (extras.getInt("KEY_TYPE") == 10001) {
                    if (!qp.this.f9662f.equals(extras.getString("CUR_ROAD_NAME")) && extras.getString("CUR_ROAD_NAME") != null) {
                        qp.this.f9662f = extras.getString("CUR_ROAD_NAME");
                        qp qpVar4 = qp.this;
                        qpVar4.b3(qpVar4.f9662f);
                    }
                    if (qp.this.f9665i != extras.getInt("SEG_REMAIN_DIS")) {
                        qp.this.f9665i = extras.getInt("SEG_REMAIN_DIS");
                    }
                    if (qp.this.f9664h != extras.getInt("ROUTE_REMAIN_DIS")) {
                        qp.this.f9664h = extras.getInt("ROUTE_REMAIN_DIS");
                        qp.this.f9668l = ((extras.getInt("ROUTE_ALL_DIS") - extras.getInt("ROUTE_REMAIN_DIS")) * 100) / extras.getInt("ROUTE_ALL_DIS");
                        z2 = true;
                    }
                    if (qp.this.f9666j != extras.getInt("CAR_DIRECTION")) {
                        qp.this.f9666j = extras.getInt("CAR_DIRECTION");
                        z2 = true;
                    }
                    if (qp.this.f9667k != extras.getInt("ROUTE_ALL_TIME")) {
                        qp.this.f9667k = extras.getInt("ROUTE_ALL_TIME");
                        z2 = true;
                    }
                    if (qp.this.f9669m != extras.getInt("ICON") && extras.getInt("KEY_TYPE") == 10001) {
                        qp.this.f9669m = extras.getInt("ICON");
                        z2 = true;
                    }
                }
                if (z2) {
                    qp.this.c3();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        public /* synthetic */ d(qp qpVar, a aVar) {
            this();
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        u0.c.f17381m.a(l0.c0.f13064n, 1);
        st.A(this.f9674r);
        ot otVar = this.f8513a;
        a aVar = null;
        otVar.f8824a = null;
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 0;
        otVar.f8832i = 0;
        otVar.f8833j = 0;
        otVar.f8838o = 0;
        if (pt.f9195c != 193) {
            return;
        }
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8832i = 1;
        st.A(this.f9673q);
        y0.g.f18089d.a(this.f9672p, 1);
        y0.g.f18090e.a(this.f9672p, 1);
        this.f9661e = new d(this, aVar);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("AUTONAVI_STANDARD_BROADCAST_SEND");
        App.c().registerReceiver(this.f9661e, intentFilter);
        c3();
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4;
        int i5;
        int i6;
        byte b2 = bArr[i2];
        if (b2 == 32) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            this.f9659c = b3 & 255;
            int i7 = 0;
            while (true) {
                iArr = this.f9660d;
                if (i7 >= iArr.length) {
                    break;
                }
                int i8 = this.f9659c;
                if (i8 == iArr[i7][0]) {
                    if (i8 == 0) {
                        break;
                    }
                    this.f9658b = i7;
                    break;
                }
                i7++;
            }
            int i9 = b4 & 255;
            if (i9 == 1) {
                if (i7 < iArr.length) {
                    l0.b0.l0(iArr[i7][1], 0);
                    return;
                }
                return;
            } else {
                if (i9 == 0) {
                    int i10 = this.f9658b;
                    if (i10 < iArr.length && i10 != 255) {
                        l0.b0.l0(iArr[i10][1], 1);
                    }
                    this.f9658b = 255;
                }
                return;
            }
        }
        if (b2 == 39) {
            byte b5 = bArr[i2 + 2];
            if (b5 == 1) {
                st.z0(127, bArr[i2 + 3] & 255);
                st.z0(128, bArr[i2 + 4] & 255);
                return;
            }
            if (b5 != 2) {
                if (b5 != 3) {
                    return;
                }
                st.z0(140, bArr[i2 + 3] & 255);
                st.z0(141, bArr[i2 + 4] & 255);
                return;
            }
            st.z0(129, bArr[i2 + 3] & 255);
            st.z0(130, bArr[i2 + 4] & 255);
            st.z0(131, bArr[i2 + 5] & 255);
            st.z0(132, bArr[i2 + 6] & 255);
            st.z0(133, bArr[i2 + 7] & 255);
            st.z0(134, bArr[i2 + 8] & 255);
            st.z0(135, bArr[i2 + 9] & 255);
            st.z0(136, bArr[i2 + 10] & 255);
            st.z0(137, bArr[i2 + 11] & 255);
            st.z0(138, bArr[i2 + 12] & 255);
            st.z0(139, bArr[i2 + 13] & 255);
            return;
        }
        if (b2 == 41) {
            switch (bArr[i2 + 2]) {
                case 1:
                    st.z0(118, bArr[i2 + 3] & 255);
                    break;
                case 2:
                    st.z0(119, bArr[i2 + 3] & 255);
                    break;
                case 3:
                    st.z0(120, bArr[i2 + 3] & 255);
                    break;
                case 4:
                    st.z0(121, bArr[i2 + 3] & 255);
                    break;
                case 5:
                    st.z0(122, bArr[i2 + 3] & 255);
                    break;
                case 6:
                    st.z0(123, bArr[i2 + 3] & 255);
                    break;
                case 7:
                    st.z0(124, bArr[i2 + 3] & 255);
                    break;
                case 8:
                    st.z0(125, bArr[i2 + 3] & 255);
                    break;
                case 9:
                    st.z0(126, bArr[i2 + 3] & 255);
                    break;
            }
        }
        if (b2 == 48) {
            st.i(bArr[i2 + 3] & 255, bArr[i2 + 2] & 255, false, 5135);
            return;
        }
        if (b2 == 54) {
            int i11 = i2 + 2;
            int i12 = bArr[i11] & 127;
            u0.d.B3((bArr[i11] & 128) != 0 ? 1000 - (i12 * 10) : (i12 * 10) + 1000);
            return;
        }
        if (b2 == 125) {
            if ((bArr[i2 + 2] & 255) != 1) {
                return;
            }
            int i13 = i2 + 3;
            l0.c0.a((bArr[i13] >> 3) & 1, (bArr[i13] >> 4) & 1, 0);
            o1.x.C(pt.f9201f, 1049, new int[]{11, bArr[i13] & 255}, null, null);
            return;
        }
        if (b2 == 127) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 56) {
            byte b6 = bArr[i2 + 2];
            byte b7 = bArr[i2 + 3];
            byte b8 = bArr[i2 + 4];
            byte b9 = bArr[i2 + 5];
            byte b10 = bArr[i2 + 6];
            byte b11 = bArr[i2 + 7];
            byte b12 = bArr[i2 + 8];
            byte b13 = bArr[i2 + 9];
            st.z0(102, b6 & 255);
            st.z0(103, b7 & 255);
            st.z0(104, b8 & 255);
            st.z0(105, b9 & 255);
            st.z0(98, b10 & 255);
            st.z0(99, b11 & 255);
            st.z0(100, b12 & 255);
            st.z0(101, b13 & 255);
            return;
        }
        if (b2 == 57) {
            byte b14 = bArr[i2 + 2];
            byte b15 = bArr[i2 + 3];
            st.z0(106, (b14 >> 7) & 1);
            st.z0(107, (b14 >> 6) & 1);
            st.z0(108, (b14 >> 5) & 1);
            st.z0(109, (b14 >> 4) & 1);
            st.z0(110, (b14 >> 3) & 1);
            st.z0(111, (b14 >> 2) & 1);
            st.z0(112, (b15 >> 7) & 1);
            st.z0(113, (b15 >> 6) & 1);
            st.z0(114, (b15 >> 5) & 1);
            st.z0(115, (b15 >> 4) & 1);
            st.z0(116, (b15 >> 3) & 1);
            st.z0(117, (b15 >> 2) & 1);
            return;
        }
        switch (b2) {
            case 34:
                u0.d.R2(l0.c0.E0(bArr[i2 + 2] & 255));
                u0.d.S2(l0.c0.E0(bArr[i2 + 3] & 255));
                u0.d.T2(l0.c0.E0(bArr[i2 + 4] & 255));
                u0.d.U2(l0.c0.E0(bArr[i2 + 5] & 255));
                break;
            case 35:
                int i14 = i2 + 2;
                st.z0(10, (bArr[i14] >> 7) & 1);
                st.z0(11, (bArr[i14] >> 6) & 1);
                st.z0(12, (bArr[i14] >> 5) & 1);
                st.z0(53, (bArr[i14] >> 4) & 1);
                st.z0(13, (bArr[i14] >> 3) & 1);
                st.z0(68, (bArr[i14] >> 2) & 1);
                st.z0(16, (bArr[i14] >> 1) & 1);
                st.z0(65, (bArr[i14] >> 0) & 1);
                int i15 = bArr[i2 + 3] & 255;
                if (i15 != 1) {
                    if (i15 == 2) {
                        i4 = 0;
                        i6 = 1;
                    } else if (i15 == 3) {
                        i4 = 0;
                        i6 = 0;
                        i5 = 1;
                    } else if (i15 == 4) {
                        i6 = 0;
                        i4 = 1;
                        i5 = 1;
                    } else if (i15 != 5) {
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
                st.z0(21, (bArr[i2 + 4] >> 0) & 255);
                int i16 = i2 + 6;
                int i17 = bArr[i16] & 255;
                if (i17 == 0) {
                    st.z0(27, -2);
                } else if (i17 != 28) {
                    st.z0(27, bArr[i16] & 255);
                } else {
                    st.z0(27, -3);
                }
                break;
            case 36:
                byte b16 = bArr[i2 + 2];
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(1, (b16 >> 7) & 1);
                    st.z0(2, (b16 >> 6) & 1);
                } else {
                    st.z0(1, (b16 >> 6) & 1);
                    st.z0(2, (b16 >> 7) & 1);
                }
                st.z0(3, (b16 >> 4) & 1);
                st.z0(4, (b16 >> 5) & 1);
                st.z0(5, (b16 >> 3) & 1);
                st.z0(0, (b16 >> 2) & 1);
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(l0.c0.f13064n);
        l0.b0.p0(l0.c0.f13065o);
        st.r0(this.f9674r);
        st.r0(this.f9673q);
        y0.g.f18089d.d(this.f9672p);
        y0.g.f18090e.d(this.f9672p);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 142) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            z.k.s(227, -32, 2, iArr[0], iArr[1]);
        } else if (i2 == 1) {
            z.k.s(227, PackageManager.INSTALL_PARSE_FAILED_CERTIFICATE_ENCODING, 2, iArr[0], iArr[1]);
        } else {
            if (i2 != 2) {
                return;
            }
            z.k.s(227, -112, 2, iArr[0], iArr[1]);
        }
    }

    public final void a3() {
        if (u0.b.f17301a0 == 0) {
            z.k.s(227, -64, 2, 0, 0);
            return;
        }
        if (u0.b.D != 1) {
            z.k.s(227, -64, 2, 255, 0);
            return;
        }
        int[] iArr = new int[8];
        iArr[0] = 227;
        iArr[1] = 192;
        iArr[2] = 5;
        iArr[3] = 1;
        iArr[4] = 1;
        int i2 = w0.d.f17792i;
        int i3 = w0.d.f17791h;
        if (i3 == 65536 || i3 == 65537 || i3 == 65538) {
            iArr[5] = 1;
        } else if (i3 == 0 || i3 == 1) {
            iArr[5] = 16;
        }
        iArr[6] = i2 & 255;
        iArr[7] = (i2 >> 8) & 255;
        z.k.s(iArr);
    }

    public final void b3(String str) {
        if (str == null) {
            str = "  ";
        }
        int length = str.length();
        int i2 = length << 1;
        byte[] bArr = new byte[i2];
        for (int i3 = 0; i3 < length; i3++) {
            int iCodePointAt = str.codePointAt(i3);
            int i4 = i3 << 1;
            bArr[i4] = (byte) ((iCodePointAt >> 8) & 255);
            bArr[i4 + 1] = (byte) (iCodePointAt & 255);
        }
        int[] iArr = new int[(i2 & 255) + 5];
        iArr[0] = -29;
        iArr[1] = -79;
        iArr[2] = (byte) (i2 + 2);
        iArr[3] = 1;
        iArr[4] = i2;
        for (int i5 = 0; i5 < i2; i5++) {
            iArr[5 + i5] = bArr[i5];
        }
        z.k.s(iArr);
    }

    public final void c3() {
        int i2 = this.f9665i;
        z.k.s(227, 176, 5, 1, 5, (i2 >> 8) & 255, i2 & 255, 0);
    }
}
