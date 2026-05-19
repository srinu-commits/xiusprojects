export JAVA_HOME=/usr/java/jdk1.6.0_26
export ANT_HOME=/apps/pmbuild/apache-ant-1.7.0
export MY_HOME=/apps/pmbuild/Payment-Services/Payment-Manager/Releases/PM-POSGW/1.7.0.0

export MYCLASSPATH=$MY_HOME/lib:$thrdjars:$MYSERVERCLASSES/log4j-1.2.6.jar:$MYSERVERCLASSES/jbossall-client.jar:$MYSERVERCLASSES/jboss-j2ee.jar:$MYSERVERCLASSES/posejbproxys.jar:$MYSERVERCLASSES/posdtos.jar:$MYSERVERCLASSES/domesticservices_1.17.0.0.jar:$MYSERVERCLASSES/jpos.jar:.:

export PATH=$PATH:$ANT_HOME/bin:$JAVA_HOME/bin

export CLASSPATH=$JAVA_HOME/lib/tools.jar:$JAVA_HOME/jre/lib/rt.jar:.:$CLASSPATH

ant -buildfile build.xml
