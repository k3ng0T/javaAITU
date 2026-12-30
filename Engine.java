class Engine {
  private boolean running;

  void start(String type){
    if(running){System.out.println(type+" engine is already running");return;}
    running=true;
    System.out.println(type+" engine started");
  }

  void stop(String type){
    if(!running){System.out.println(type+" engine is already off");return;}
    running=false;
    System.out.println(type+" engine stopped");
  }
}
