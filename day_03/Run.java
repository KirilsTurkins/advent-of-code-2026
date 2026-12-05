void main(String[] ABCsucks) throws Exception {
    var abc = System.getenv("LOCALAPPDATA") + "/Programs/CWI-ABC/abc-windows-x64-cygwin/abcexe.exe";

    new ProcessBuilder(abc, "-w", ".", "-i", "trees")
            .redirectInput(new File("data"))
            .start()
            .waitFor();

    new ProcessBuilder(abc, "-w", ".", ABCsucks[0].equals("2") ? "solution_part_02.abc" : "solution_part_01.abc")
            .inheritIO()
            .redirectInput(new File("NUL")).start().waitFor();
}
