using System;
using System.Collections.Generic;
using System.ComponentModel.Composition;
using System.ComponentModel.Composition.Hosting;
using System.IO;
using System.Linq;
using System.Reflection;
using MefCalculator;

namespace SimpleCalculator2
{
    public class Program
    {
        static readonly string MyApplicationPath = Assembly.GetEntryAssembly().Location;
        static readonly string MyApplicationDirectory = Path.GetDirectoryName(MyApplicationPath);

        [Export(typeof(ICalculator))]
        public class MySimpleCalculator : ICalculator
        {
            [ImportMany]
            public IEnumerable<Lazy<IOperation, IOperationData>> Operations { get; set; }

            public string Calculate(string input)
            {
                int left, right;
                char operation;
                int fn = FindFirstNonDigit(input); // Finds the operator
                if (fn < 0)
                {
                    return "Could not parse command.";
                }
                operation = input[fn];
                try
                {
                    left = int.Parse(input.Substring(0, fn));
                    right = int.Parse(input.Substring(fn + 1));
                }
                catch (Exception)
                {
                    return "Could not parse command.";
                }
                foreach (Lazy<IOperation, IOperationData> i in Operations)
                {
                    if (i.Metadata.Symbol == operation)
                    {
                        return i.Value.Operate(left, right).ToString();
                    }
                }
                return "Operation not found!";
            }

            private int FindFirstNonDigit(string s)
            {
                for (int i = 0; i < (s?.Length ?? 0); i++)
                {
                    if (!char.IsDigit(s[i]))
                    {
                        return i;
                    }
                }
                return -1;
            }
        }

        private class MySimpleCalculatorComposition
        {
            readonly CompositionContainer _container;
            public readonly bool HasExtensions;

            [Import(typeof(ICalculator))]
            public ICalculator Calculator { get; set; }

            public MySimpleCalculatorComposition()
            {
                var catalog = new AggregateCatalog();

                catalog.Catalogs.Add(new AssemblyCatalog(typeof(MefCalculator.ICalculator).Assembly));

                catalog.Catalogs.Add(new AssemblyCatalog(typeof(MySimpleCalculatorComposition).Assembly));

                string extensionsDir = Path.Combine(MyApplicationDirectory, "Extensions");
                if (Directory.Exists(extensionsDir))
                {
                    catalog.Catalogs.Add(new DirectoryCatalog(extensionsDir));
                    HasExtensions = true;
                }

                _container = new CompositionContainer(catalog);

                try
                {
                    _container.ComposeParts(this);
                }
                catch (Exception ex)
                {
                    Console.WriteLine(ex.ToString());
                }
            }
        }

        static void Main(string[] args)
        {
            var o = new MySimpleCalculatorComposition();
            if (o.HasExtensions)
            {
                Console.WriteLine("Extensions loaded.");
            }
            Console.WriteLine("Enter Command:");
            while (true)
            {
                string s = Console.ReadLine();
                if (s == null)
                {
                    break; // Detect Ctrl+C
                }
                Console.WriteLine(o.Calculator.Calculate(s));
            }
            Console.WriteLine("Exited");
        }
    }
}
