public class ordenaVetor {

    private int v[];

    public void ordenaMeuVetor(int v[]) {

        int i, j, aux;

        for (i = 0; i < v.length; i++) {
            for (j = 0; j < v.length; j++) {

                if (v[i] < v[j]) {
                    aux = v[i];
                    v[i] = v[j];
                    v[j] = aux;
                }
            }
        }
    }


    public void imprimeMeuVetor(int v[]) {

        for (int i = 0; i < v.length; i++) {
            System.out.print(v[i] + " ");
        }

    }

    public void somaMeuVetor(int v[]) {

        int soma = 0;

        for (int i = 0; i < v.length; i++) {
            soma += v[i];
        }

        System.out.println(soma);
    }

}