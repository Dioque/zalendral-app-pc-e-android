package com.zalendral.server;

import io.netty.bootstrap.ServerBootstrap;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioServerSocketChannel;

public class ServerLauncher {
    public static void main(String[] args) {
        // 1. Grupos de Threads: O Netty é multithread.
        // O bossGroup aceita novas conexões.
        EventLoopGroup bossGroup = new NioEventLoopGroup(1);
        // O workerGroup processa o tráfego das conexões aceitas.
        EventLoopGroup workerGroup = new NioEventLoopGroup();

        try {
            // 2. Bootstrap: Configuração de inicialização do servidor.
            ServerBootstrap b = new ServerBootstrap();
            b.group(bossGroup, workerGroup)
                .channel(NioServerSocketChannel.class) // Define que usaremos Sockets TCP
                .childHandler(new ChannelInitializer<SocketChannel>() {
                    @Override
                    public void initChannel(SocketChannel ch) {
                        // 1. Adicionamos o decodificador (Transforma bytes em Objeto)
                        // 2. Adicionamos o codificador (Transforma Objeto em bytes)
                        // Por enquanto, vamos criar um Handler para imprimir as mensagens
                        ch.pipeline().addLast(new ChannelInboundHandlerAdapter() {
                            @Override
                            public void channelRead(ChannelHandlerContext ctx, Object msg) {
                                System.out.println("Chegou algo do cliente!");
                            }
                        });
                    }
                });

            System.out.println("Servidor Zalendral iniciado na porta 8080...");

            // 4. Bind: Abre a porta 8080 para receber conexões.
            ChannelFuture f = b.bind(8080).sync();
            f.channel().closeFuture().sync();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Desliga o servidor de forma limpa.
            workerGroup.shutdownGracefully();
            bossGroup.shutdownGracefully();
        }
    }
}
