FROM amazoncorretto:21

RUN uname -a

RUN apk update

# Install Maven
RUN apk add --update maven

RUN apk add pandoc -y
RUN apk add pdflatex -y
RUN apk add texlive-latex-base texlive-fonts-recommended texlive-latex-extra -y
RUN mkdir -p /simplewebapp
COPY ./src /simplewebapp
WORKDIR /simplewebapp
RUN mvn package
RUN sh /target/bin/simplewebapp
