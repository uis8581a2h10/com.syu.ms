package u;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Slog;
import java.util.Stack;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static String[] f17208f = {"CMD_CHANNEL_HALF_CONNECTED", "CMD_CHANNEL_FULL_CONNECTION", "CMD_CHANNEL_FULLY_CONNECTED", "CMD_CHANNEL_DISCONNECT", "CMD_CHANNEL_DISCONNECTED"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f17209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Handler f17210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Messenger f17211c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Messenger f17212d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C0111b f17213e;

    /* JADX INFO: renamed from: u.b$b, reason: collision with other inner class name */
    public final class C0111b implements IBinder.DeathRecipient {
        public C0111b() {
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            b.this.g(4);
        }
    }

    public static class c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static Stack<c> f17215d = new Stack<>();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static int f17216e = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public HandlerThread f17217a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public a f17218b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Messenger f17219c;

        public class a extends Handler {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Object f17220a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public Message f17221b;

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                Message messageObtain = Message.obtain();
                this.f17221b = messageObtain;
                messageObtain.copyFrom(message);
                synchronized (this.f17220a) {
                    this.f17220a.notify();
                }
            }

            public a(Looper looper) {
                super(looper);
                this.f17220a = new Object();
            }
        }

        public static c b() {
            c cVarPop;
            synchronized (f17215d) {
                if (f17215d.isEmpty()) {
                    cVarPop = new c();
                    StringBuilder sb = new StringBuilder();
                    sb.append("SyncHandler-");
                    int i2 = f17216e;
                    f17216e = i2 + 1;
                    sb.append(i2);
                    HandlerThread handlerThread = new HandlerThread(sb.toString());
                    cVarPop.f17217a = handlerThread;
                    handlerThread.start();
                    cVarPop.f17218b = new a(cVarPop.f17217a.getLooper());
                    cVarPop.f17219c = new Messenger(cVarPop.f17218b);
                } else {
                    cVarPop = f17215d.pop();
                }
            }
            return cVarPop;
        }

        public static Message d(Messenger messenger, Message message) {
            c cVarB = b();
            try {
                if (messenger == null || message == null) {
                    cVarB.f17218b.f17221b = null;
                } else {
                    message.replyTo = cVarB.f17219c;
                    synchronized (cVarB.f17218b.f17220a) {
                        messenger.send(message);
                        cVarB.f17218b.f17220a.wait();
                    }
                }
            } catch (RemoteException unused) {
                cVarB.f17218b.f17221b = null;
            } catch (InterruptedException unused2) {
                cVarB.f17218b.f17221b = null;
            }
            Message message2 = cVarB.f17218b.f17221b;
            cVarB.c();
            return message2;
        }

        public final void c() {
            synchronized (f17215d) {
                f17215d.push(this);
            }
        }
    }

    public static void f(String str) {
        Slog.d("AsyncChannel", str);
    }

    public void b(Context context, Handler handler, Messenger messenger) {
        d(context, handler, messenger);
        h(0);
    }

    public int c(Context context, Handler handler, Messenger messenger) {
        d(context, handler, messenger);
        return 0;
    }

    public void d(Context context, Handler handler, Messenger messenger) {
        this.f17209a = context;
        this.f17210b = handler;
        this.f17211c = new Messenger(this.f17210b);
        this.f17212d = messenger;
    }

    public void e() {
        try {
            Message messageObtain = Message.obtain();
            messageObtain.what = 69636;
            messageObtain.replyTo = this.f17211c;
            this.f17212d.send(messageObtain);
        } catch (Exception unused) {
        }
        if (this.f17210b != null) {
            g(0);
        }
        Messenger messenger = this.f17212d;
        if (messenger == null || this.f17213e == null) {
            return;
        }
        messenger.getBinder().unlinkToDeath(this.f17213e, 0);
    }

    public final void g(int i2) {
        Message messageObtainMessage = this.f17210b.obtainMessage(69636);
        messageObtainMessage.arg1 = i2;
        messageObtainMessage.obj = this;
        messageObtainMessage.replyTo = this.f17212d;
        this.f17210b.sendMessage(messageObtainMessage);
    }

    public final void h(int i2) {
        Message messageObtainMessage = this.f17210b.obtainMessage(69632);
        messageObtainMessage.arg1 = i2;
        messageObtainMessage.obj = this;
        messageObtainMessage.replyTo = this.f17212d;
        this.f17213e = new C0111b();
        try {
            this.f17212d.getBinder().linkToDeath(this.f17213e, 0);
        } catch (RemoteException unused) {
            this.f17213e = null;
            messageObtainMessage.arg1 = 1;
        }
        this.f17210b.sendMessage(messageObtainMessage);
    }

    public void i(Message message, int i2, Object obj) {
        Message messageObtain = Message.obtain();
        messageObtain.what = i2;
        messageObtain.obj = obj;
        j(message, messageObtain);
    }

    public void j(Message message, Message message2) {
        try {
            message2.replyTo = this.f17211c;
            message.replyTo.send(message2);
        } catch (RemoteException e2) {
            f("TODO: handle replyToMessage RemoteException" + e2);
            e2.printStackTrace();
        }
    }

    public void k(int i2) {
        Message messageObtain = Message.obtain();
        messageObtain.what = i2;
        p(messageObtain);
    }

    public void l(int i2, int i3) {
        Message messageObtain = Message.obtain();
        messageObtain.what = i2;
        messageObtain.arg1 = i3;
        p(messageObtain);
    }

    public void m(int i2, int i3, int i4) {
        Message messageObtain = Message.obtain();
        messageObtain.what = i2;
        messageObtain.arg1 = i3;
        messageObtain.arg2 = i4;
        p(messageObtain);
    }

    public void n(int i2, int i3, int i4, Object obj) {
        Message messageObtain = Message.obtain();
        messageObtain.what = i2;
        messageObtain.arg1 = i3;
        messageObtain.arg2 = i4;
        messageObtain.obj = obj;
        p(messageObtain);
    }

    public void o(int i2, Object obj) {
        Message messageObtain = Message.obtain();
        messageObtain.what = i2;
        messageObtain.obj = obj;
        p(messageObtain);
    }

    public void p(Message message) {
        message.replyTo = this.f17211c;
        try {
            this.f17212d.send(message);
        } catch (RemoteException unused) {
            g(2);
        }
    }

    public Message q(int i2) {
        Message messageObtain = Message.obtain();
        messageObtain.what = i2;
        return u(messageObtain);
    }

    public Message r(int i2, int i3) {
        Message messageObtain = Message.obtain();
        messageObtain.what = i2;
        messageObtain.arg1 = i3;
        return u(messageObtain);
    }

    public Message s(int i2, int i3, int i4) {
        Message messageObtain = Message.obtain();
        messageObtain.what = i2;
        messageObtain.arg1 = i3;
        messageObtain.arg2 = i4;
        return u(messageObtain);
    }

    public Message t(int i2, Object obj) {
        Message messageObtain = Message.obtain();
        messageObtain.what = i2;
        messageObtain.obj = obj;
        return u(messageObtain);
    }

    public Message u(Message message) {
        return c.d(this.f17212d, message);
    }
}
