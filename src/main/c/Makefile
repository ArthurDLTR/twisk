CC = gcc
SRC = client.c
OBJ = $(SRC:%.c=%.o) ../ressources/codeC/programmeC.o
OPC = -Wall
OPE = -shared
PROG = main

# Ligne de commande export à utiliser avant de lancer l'exécutable
# export LD_LIBRARY_PATH=$LD_LIBRARY_PATH:.

%.o: $(SRC)
	$(CC) $(OPC) -fPIC -c $(SRC)

$(PROG): libTwisk.so
	$(CC) $(OPC) -L. $@.c -o $@ -lTwisk

libTwisk.so: $(OBJ)
	$(CC) $(OPE) $^ -o $@

doc: $(PROG)
	doxygen ./$^
	make -C latex

clean:
	rm -f *~ *.o $(PROG)
	rm -rf latex html