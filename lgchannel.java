public class logChannel extends channelDecorator
{
    public logChannel (Channel decoratedChannel)
    {
        super(decoratedChannel);
    }

    public void send (Message m)
    {
        System.out.println("Sending message: " + m.getContent());
        this.decoratedChannel.send(m);
    }

    public Message receive()
    {
        Message m = this.decoratedChannel.receive();

        if (m != null)
        {
            System.out.println("Receiving message: " + m.getContent());
        }
        return m;
    }
}