using System.ComponentModel.Composition;
using MefCalculator;

namespace ExtendedOperations
{
    [Export(typeof(IOperation))]
    [ExportMetadata("Symbol", '%')]
    public class Modulo : IOperation
    {
        public int Operate(int left, int right)
        {
            return left % right;
        }
    }
}
