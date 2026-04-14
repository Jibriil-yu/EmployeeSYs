package ch3_CollectionAndStack;

    public class NonGeneric {
        public static void main(String[] args) {
            IntegerMsgSender intMsg = new IntegerMsgSender(20);
            intMsg.send();
            DoubleMsgSender dblMsg = new DoubleMsgSender(20.5);
            dblMsg.send();
            StringMsgSender strMsg = new StringMsgSender("Hello");
            strMsg.send();
        }
    }

    class IntegerMsgSender {
        int message;

        IntegerMsgSender(int message) {
            this.message = message;
        }

        public void send() {
            System.out.println("The sent message is " + message);
        }
    }

    class DoubleMsgSender {
        double message;

        DoubleMsgSender(double message) {
            this.message = message;
        }

        public void send() {
            System.out.println("The sent message is " + message);
        }
    }

    class StringMsgSender {
        String message;

        StringMsgSender(String message) {
            this.message = message;
        }

        public void send() {
            System.out.println("The sent message is " + message);
        }
    }


