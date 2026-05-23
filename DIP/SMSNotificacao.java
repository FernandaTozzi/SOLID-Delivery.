package DIP;

public class SMSNotificacao implements CanalNotificacao {
    public void enviar(String mensagem) {
        System.out.println("SMS enviado: " + mensagem);
    }
}
