Console.Write("Введите количество голосов: ");
int smsCount = Convert.ToInt32(Console.ReadLine());
int[,] votingResult = new int[2, 16];
int numberPair = 0;

for (int i = 0; i < 16; i++)
{
    votingResult[0, i] = i + 1;
}

for (int i = 0; i < smsCount; i++)
{
    Console.Write($"Номер голосующего {i + 1}: ");
    numberPair = Convert.ToInt32(Console.ReadLine());
    votingResult[1, numberPair - 1]++;
}

Console.WriteLine(" ");

for (int j = 0; j < 16; j++)
{
    Console.WriteLine(votingResult[0, j] + " - " + votingResult[1, j] + " голоса(ов)");
}

for (int i = 0; i < 16 - 1; i++)
{
    for (int j = 0; j < 16 - i - 1; j++)
    {
        if (votingResult[1, j] < votingResult[1, j + 1])
        {
            int tempVotes = votingResult[1, j];
            votingResult[1, j] = votingResult[1, j + 1];
            votingResult[1, j + 1] = tempVotes;

            int tempPair = votingResult[0, j];
            votingResult[0, j] = votingResult[0, j + 1];
            votingResult[0, j + 1] = tempPair;
        }
    }
}

Console.WriteLine("\nРезультаты голосования: ");

for (int j = 0; j < 16; j++)
{
    Console.WriteLine(votingResult[0, j] + " - " + votingResult[1, j] + " голоса(ов)");
}