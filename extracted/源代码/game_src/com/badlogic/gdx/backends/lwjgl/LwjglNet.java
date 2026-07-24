// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.badlogic.gdx.backends.lwjgl;

import org.lwjgl.Sys;
import com.badlogic.gdx.net.NetJavaSocketImpl;
import com.badlogic.gdx.net.Socket;
import com.badlogic.gdx.net.SocketHints;
import com.badlogic.gdx.net.NetJavaServerSocketImpl;
import com.badlogic.gdx.net.ServerSocket;
import com.badlogic.gdx.net.ServerSocketHints;
import com.badlogic.gdx.net.NetJavaImpl;
import com.badlogic.gdx.Net;

public class LwjglNet implements Net
{
    NetJavaImpl netJavaImpl;
    
    public LwjglNet() {
        this.netJavaImpl = new NetJavaImpl();
    }
    
    @Override
    public void sendHttpRequest(final HttpRequest httpRequest, final HttpResponseListener httpResponseListener) {
        this.netJavaImpl.sendHttpRequest(httpRequest, httpResponseListener);
    }
    
    @Override
    public void cancelHttpRequest(final HttpRequest httpRequest) {
        this.netJavaImpl.cancelHttpRequest(httpRequest);
    }
    
    @Override
    public ServerSocket newServerSocket(final Protocol protocol, final String ipAddress, final int port, final ServerSocketHints hints) {
        return new NetJavaServerSocketImpl(protocol, ipAddress, port, hints);
    }
    
    @Override
    public ServerSocket newServerSocket(final Protocol protocol, final int port, final ServerSocketHints hints) {
        return new NetJavaServerSocketImpl(protocol, port, hints);
    }
    
    @Override
    public Socket newClientSocket(final Protocol protocol, final String host, final int port, final SocketHints hints) {
        return new NetJavaSocketImpl(protocol, host, port, hints);
    }
    
    @Override
    public boolean openURI(final String URI) {
        return Sys.openURL(URI);
    }
}
