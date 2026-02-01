package com.zalendral;

import io.netty.bootstrap.Bootstrap;
import io.netty.buffer.Unpooled;
import io.netty.channel.*;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioSocketChannel;

public class NettyClient {
    private String host;
    private int porta;

    public NettyClient(String host, int porta) {
        this.host = host;
        this.porta = porta;
    }

    public void conectar() {
        EventLoopGroup group = new NioEventLoopGroup();
        try {
            Bootstrap b = new Bootstrap();
            b.group(group)
                .channel(NioSocketChannel.class)
                .handler(new ChannelInitializer<SocketChannel>() {
                    @Override
                    public void initChannel(SocketChannel ch) {
                        // Aqui no futuro colocaremos o KRYO
                        System.out.println("Conectado ao servidor!");
                    }
                });

            // No NettyClient.java
            ChannelFuture f = b.connect(host, porta).sync();
            f.channel().writeAndFlush(Unpooled.copiedBuffer("Oi Aura, sou o cliente!".getBytes()));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
