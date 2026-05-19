set JAVA_HOME=C:\j2sdk1.4.2_13
set MY_HOME=E:\source\FTPWatcher
set ANT_ARGS=-Dbasedir="%MY_HOME%"
set ANT_HOME=D:\ant
set MYSERVERCLASSES=%MY_HOME%\lib
set thrdjars=%thrdjars%;%ANT_HOME%\lib\ant.jar;%ANT_HOME%\lib\optional.jar;%ANT_HOME%\lib\xercesImpl.jar;%ANT_HOME%\lib\xml-apis.jar;
set MYCLASSPATH=%thrdjars%;%JAVA_HOME%\jre\lib\rt.jar;%MYSERVERCLASSES%\commons-net-1.4.1.jar;%MYSERVERCLASSES%\concurrent.jar;%MYSERVERCLASSES%\jakarta-oro.jar;%MYSERVERCLASSES%\jboss-common-client.jar;%MYSERVERCLASSES%\jboss-deployment.jar;%MYSERVERCLASSES%\jboss-j2ee.jar;%MYSERVERCLASSES%\jboss-system-client.jar;%MYSERVERCLASSES%\jbossmq-client.jar;%MYSERVERCLASSES%\jnp-client.jar;%MYSERVERCLASSES%\log4j-1.2.6.jar;%MYSERVERCLASSES%;.;
set PATH=%PATH%;%ANT_HOME%\bin
echo %CLASSPATH%

ant -buildfile build.xml